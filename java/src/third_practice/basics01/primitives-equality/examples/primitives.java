public class primitives{
    public static void main(String[] args) {
        
        //примеры примитивов

        int a = 100;
        int b = 100

        System.out.println(a == b) 
        // вывод - false
        // если = то это приравнивание

        // примеры сравнения строк

        String s1 = new String("java");
        String s2 = new String("java");
        System.out.println(s1 == s2) //false потому что ссылки ведут на разные переменные

        // для сравнения используем equals

        System.out.println(s1.equals(s2)); //true - потому что сравнивает по наполнению

        // IntegerCache, примеры с правильным и неправильным диапазоном

        Integer x1 = 127;
        Integer x2 = 127;
        Integer y1 = 128;
        Integer y2 = 128;

        System.out.println(x1 == x2) //true - тк в правильном диапазоне и значения равны

        System.out.println(y1 == y2) //false - тк диапазон неправильный, кэширование значений ломается

        
    }
}