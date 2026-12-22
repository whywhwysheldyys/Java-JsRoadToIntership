public class Examples {
    public static void main(String[] args) {

        String poolA = "java";
        String poolB = "java";
        String heapC = new String("java");

        System.out.println(poolA == poolB); // true - потому что находится в общем пуле строк

        System.out.println(poolA == heapC); // false - потому что находится в heap, в отдельно выделенной памяти
    }
}