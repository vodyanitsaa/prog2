namespace Elmelet;

public static class PyUtils{

    public static List<int> range(int a, int b){
        List<int> lista1 = new List<int>();
        for(int i = a; i < b; ++i){
            lista1.Add(i);
        }
        return lista1;
    }

    public static List<int> range(int a){
        List<int> lista2 = new List<int>();
        for(int i = 0; i < a; ++i){
            lista2.Add(i);
        }
        return lista2;
    }

    public static List<int> range(int a, int b, int h){
        List<int> lista3 = new List<int>();
        for(int i = a; i < b; i += h){
            lista3.Add(i);
        }
        return lista3;
    }
}