package functions;

import java.io.*;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedListTabulatedFunction implements TabulatedFunction, Externalizable {
    private static class FunctionNode {
        private FunctionPoint point;
        private FunctionNode prev;
        private FunctionNode next;

        FunctionNode(FunctionPoint point) {
            this.point = point;
            this.prev = this;
            this.next = this;
        }
    }

    private FunctionNode head = new FunctionNode(null);
    private int pointsCount = 0;
    private FunctionNode lastNode = head;
    private int lastIndex = -1;

    @Override
    public Iterator<FunctionPoint> iterator() {
        return new Iterator<FunctionPoint>() {
            private FunctionNode node = head.next;

            @Override
            public boolean hasNext() {
                return node != head;
            }

            @Override
            public FunctionPoint next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                FunctionPoint res = new FunctionPoint(node.point);
                node = node.next;
                return res;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    public static class LinkedListTabulatedFunctionFactory implements TabulatedFunctionFactory {
        @Override
        public TabulatedFunction createTabulatedFunction(double leftX, double rightX, int pointsCount) {
            return new LinkedListTabulatedFunction(leftX, rightX, pointsCount);
        }

        @Override
        public TabulatedFunction createTabulatedFunction(double leftX, double rightX, double[] values) {
            return new LinkedListTabulatedFunction(leftX, rightX, values);
        }

        @Override
        public TabulatedFunction createTabulatedFunction(FunctionPoint[] points) {
            return new LinkedListTabulatedFunction(points);
        }
    }

    public LinkedListTabulatedFunction(FunctionPoint[] points) {
        if (points.length < 2) {
            throw new IllegalArgumentException("Количество точек должно быть не меньше двух");
        }
        for (int i = 1; i < points.length; ++i) {
            if (points[i].getX() <= points[i - 1].getX()) {
                throw new IllegalArgumentException("Точки не упорядочены по значению абсциссы");
            }
        }

        for (FunctionPoint p : points) {
            addNodeToTail().point = new FunctionPoint(p); // копия — инкапсуляция
        }
    }

    public LinkedListTabulatedFunction(double leftX, double rightX, int pCnt) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Левая граница должна быть меньше правой");
        }
        if (pCnt < 2) {
            throw new IllegalArgumentException("Количество точек должно быть не меньше двух");
        }

        double step = (rightX - leftX) / (pCnt - 1);
        for (int i = 0; i < pCnt; ++i) {
            addNodeToTail().point = new FunctionPoint(leftX + i * step, 0);
        }

        head.prev.point.setX(rightX);
    }

    public LinkedListTabulatedFunction(double leftX, double rightX, double[] values) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Левая граница должна быть меньше правой");
        }
        if (values.length < 2) {
            throw new IllegalArgumentException("Количество точек должно быть не меньше двух");
        }

        double step = (rightX - leftX) / (values.length - 1);
        for (int i = 0; i < values.length; ++i) {
            addNodeToTail().point = new FunctionPoint(leftX + i * step, values[i]);
        }

        head.prev.point.setX(rightX);
    }

    private FunctionNode getNodeByIndex(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException(
                    "Индекс лежит вне диапазона");
        }

        FunctionNode node = head;
        int current = (index + 1 <= pointsCount - index) ? -1 : pointsCount;

        if (Math.abs(index - lastIndex) <= Math.abs(index - current)) {
            node = lastNode;
            current = lastIndex;
        }

        while (current < index) {
            node = node.next;
            current++;
        }
        while (current > index) {
            node = node.prev;
            current--;
        }

        lastNode = node;
        lastIndex = index;
        return node;
    }

    private FunctionNode addNodeToTail() {
        FunctionNode newNode = new FunctionNode(null);
        FunctionNode tail = head.prev;

        newNode.prev = tail;
        newNode.next = head;
        tail.next = newNode;
        head.prev = newNode;

        pointsCount++;
        return newNode;
    }

    private FunctionNode addNodeByIndex(int index) {
        if (index < 0 || index > pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException(
                    "Индекс лежит вне диапазона");
        }

        FunctionNode nextNode = (index == pointsCount) ? head : getNodeByIndex(index);
        FunctionNode prevNode = nextNode.prev;
        FunctionNode newNode = new FunctionNode(null);

        newNode.prev = prevNode;
        newNode.next = nextNode;
        prevNode.next = newNode;
        nextNode.prev = newNode;

        pointsCount++;
        lastNode = newNode;
        lastIndex = index;
        return newNode;
    }

    private FunctionNode deleteNodeByIndex(int index) {
        FunctionNode node = getNodeByIndex(index);
        FunctionNode prevNode = node.prev;
        FunctionNode nextNode = node.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;

        pointsCount--;
        lastNode = prevNode;
        lastIndex = index - 1;

        node.prev = null;
        node.next = null;
        return node;
    }

    public double getLeftDomainBorder() {
        return head.next.point.getX();
    }

    public double getRightDomainBorder() {
        return head.prev.point.getX();
    }

    public double getFunctionValue(double x) {
        if (x < getLeftDomainBorder() || x > getRightDomainBorder()) {
            return Double.NaN;
        }

        FunctionNode node = head.next;
        while (node.next.point.getX() < x) {
            node = node.next;
        }

        double x1 = node.point.getX();
        double y1 = node.point.getY();
        double x2 = node.next.point.getX();
        double y2 = node.next.point.getY();

        return y1 + (y2 - y1) * (x - x1) / (x2 - x1);
    }

    public int getPointsCount() { return pointsCount; }

    public FunctionPoint getPoint(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException(
                    "Индекс лежит вне диапазона");
        }
        return new FunctionPoint(getNodeByIndex(index).point);
    }

    private void checkX(FunctionNode node, double x) throws InappropriateFunctionPointException {
        boolean left  = (node.prev == head) || (x > node.prev.point.getX());
        boolean right = (node.next == head) || (x < node.next.point.getX());

        if (!(left && right)) {
            throw new InappropriateFunctionPointException(
                    "Координата x лежит вне интервала соседних точек");
        }
    }

    public void setPoint(int index, FunctionPoint point) throws InappropriateFunctionPointException {
        FunctionNode node = getNodeByIndex(index);
        checkX(node, point.getX());
        node.point = new FunctionPoint(point);
    }

    public double getPointX(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException(
                    "Индекс лежит вне диапазона");
        }
        return getNodeByIndex(index).point.getX();
    }

    public void setPointX(int index, double x) throws InappropriateFunctionPointException {
        FunctionNode node = getNodeByIndex(index);
        checkX(node, x);
        node.point.setX(x);
    }

    public double getPointY(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException(
                    "Индекс лежит вне диапазона");
        }
        return getNodeByIndex(index).point.getY();
    }

    public void setPointY(int index, double y) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException(
                    "Индекс лежит вне диапазона");
        }
        getNodeByIndex(index).point.setY(y);
    }

    public void deletePoint(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new FunctionPointIndexOutOfBoundsException(
                    "Индекс лежит вне диапазона");
        }
        if (pointsCount < 3) {
            throw new IllegalStateException("Нельзя удалить точку: точек меньше трёх");
        }

        deleteNodeByIndex(index);
    }

    public void addPoint(FunctionPoint point) throws InappropriateFunctionPointException {
        FunctionNode node = head.next;
        int index = 0;
        while (node != head && node.point.getX() < point.getX()) {
            node = node.next;
            index++;
        }

        if (node != head && node.point.getX() == point.getX()) {
            throw new InappropriateFunctionPointException(
                    "Точка с таким x уже существует");
        }

        addNodeByIndex(index).point = new FunctionPoint(point);
    }

    public LinkedListTabulatedFunction() { }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(pointsCount);
        FunctionNode node = head.next;
        while (node != head) {
            out.writeDouble(node.point.getX());
            out.writeDouble(node.point.getY());
            node = node.next;
        }
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException {
        int count = in.readInt();
        for (int i = 0; i < count; ++i) {
            double x = in.readDouble();
            double y = in.readDouble();
            addNodeToTail().point = new FunctionPoint(x, y);
        }
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("{");
        FunctionNode node = head.next;
        while (node != head) {
            sb.append(node.point);
            if (node.next != head) sb.append(", ");
            node = node.next;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof TabulatedFunction other1)) return false;

        if (o instanceof LinkedListTabulatedFunction other2) {
            if (pointsCount != other2.getPointsCount()) return false;
            FunctionNode a = head.next;
            FunctionNode b = other2.head.next;
            while (a != head) {
                if (!a.point.equals(b.point)) return false;
                a = a.next;
                b = b.next;
            }
            return true;
        }

        if (pointsCount != other1.getPointsCount()) return false;
        FunctionNode node = head.next;
        for (int i = 0; i < pointsCount; ++i) {
            if (!node.point.equals(other1.getPoint(i))) return false;
            node = node.next;
        }
        return true;
    }

    @Override
    public int hashCode(){
        int hash = pointsCount;
        FunctionNode node = head.next;
        while (node != head) {
            hash = (hash * 31) + node.point.hashCode();
            node = node.next;
        }
        return hash;
    }

    @Override
    public Object clone() {
        try {
            LinkedListTabulatedFunction res = (LinkedListTabulatedFunction) super.clone();
            res.head = new FunctionNode(null);
            FunctionNode tail = res.head;
            FunctionNode node = head.next;

            while (node != head) {
                FunctionNode copy = new FunctionNode((FunctionPoint) node.point.clone());
                copy.prev = tail;
                tail.next = copy;
                tail = copy;
                node = node.next;
            }
            tail.next = res.head;
            res.head.prev = tail;

            res.lastNode = res.head;
            res.lastIndex = -1;
            return res;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }
}
