import java.util.*;

public class FrameWork {
    public static void main(String[] args) {
        // collection Frame Work in java

//        ArrayList<Integer> List = new ArrayList<>();
//
//        // add
//        List.add(10);
//        List.add(20);
//        List.add(30);
//        System.out.println(List);
//        List.add(40);
//        System.out.println(List);
//
//
//        // remove
//
//        List.remove(0);
//        List.remove(1);
//        System.out.println(List);
//
//        // ADD all
//
//        List<Integer> list = new ArrayList<>();
//        list.add(10);
//        list.add(30);
//
//        List.addAll(list);
//        System.out.println(List);
//        List.removeAll(list);
//        System.out.println(list);
//
//        List.add(10);
//        List.add(20);
//
//
//        // I want to iterate in my given list
//
//        Iterator<Integer> iterat = List.iterator();
//        while (iterat.hasNext()){
//            System.out.println("Element in List " + iterat.next()) ;
//        }
        // get and set.
//        List<Integer>list2 = new ArrayList<>();
//        list2.add(10);
//        list2.add(30);
//        list2.add(40);
//        System.out.println("print the given list: " + list2.get(0));
//        System.out.println("print before Set: " + list2);
//
//        list2.set(0,100);
//        System.out.println("print after set: " + list2);


        // toArray

//        ArrayList<Integer> List = new ArrayList<>();
//        List.add(10);
//        List.add(29);
//        List.add(30);
//        List.add(40);
//
//        Object[] arr = List.toArray();
//
//        for(Object obj : arr){
//            System.out.println(obj);
//        }

//        // check number present in the list use (Contain)
//        System.out.println(List.contains(20));
//
//        List<Integer> newlist = (List<Integer>) List.clone();
//        System.out.println(newlist);
//
//
//
//      Queue
//
//        Deque<Integer> q = new LinkedList<>();
//
//        q.add(10);// if insertation is empty in add so it throws a exception
//        // so at the place of add we are using offer
//        q.offer(29);//==>  add replace to offer because it prevent to exception throws
//        q.offer(30);
//        System.out.println(q);
//
//        // at the place of remove use poll to prevent exception hendling
//        System.out.println("remeve element " + q.poll());
//        System.out.println(q);
//
//        q.peek(); // at the place of element use peek to fetch head it prevent to exception hendling
//        System.out.println("peeking data from queue" + q.peek());
//
//        // priority Queue
//        Queue<Integer> pque = new PriorityQueue<>();
//
//        pque.add(50);
//        pque.offer(29);
//        pque.offer(30);
//        System.out.println(pque);
//        System.out.println(pque.poll());


        // set
//        1. using Hashset


//        Set<Integer> st = new TreeSet<>();
//
//        st.add(50);
//        st.add(10);
//        st.add(20);
//        st.add(30);
//        st.add(10);
//
//        System.out.println("size of set: " + st.size());
//        System.out.println("print set : " + st);
//
//        Set<Integer> set1 = new LinkedHashSet<>();
//        Set<Integer> set2 = new LinkedHashSet<>();
//
//        set1.add(1);
//        set1.add(2);
//        set1.add(3);
//        set1.add(4);
//
//        set2.add(5);
//        set2.add(6);
//        set2.add(1);
//        set2.add(3);
//
//        set1.retainAll(set2);
//        System.out.println(set1);
//        System.out.println(set1.containsAll(set2));


//        Map basics

//         Map<String, String> maping = new HashMap<>();
//         maping.put("IN", "India");
//         maping.put("US", "USA");
//         maping.put("CA", "Canada");
//         maping.put("FR", "France");
//
//        System.out.println("maping representation: " +maping);
//
//
//        HashMap<String, String> table = new HashMap<>();
//        table.put("AF", "Africa");
//        System.out.println("table before" + table);
//        table.putAll(maping);
//        System.out.println("table representation: " + table);
//
//        System.out.println(table.remove("IN"));
//        System.out.println(table);
//        table.putIfAbsent("IN", "India");
//        System.out.println(table);
//        System.out.println(table.getOrDefault("F", "None"));
//
//        System.out.println(table.containsValue("India"));
//
//        table.replace("IN", "Indonicia");
//        System.out.println(table);
//
//        Set<String> keyset = table.keySet();
//        System.out.println("Key set in my map: " + keyset);
//
//        Collection<String> values = table.values();
//        System.out.println("values in  my map: " + values);
//
//        Set<Map.Entry<String,String>> enteryset = table.entrySet();
//        System.out.println("entery set in my map: " + enteryset);


//        List<Integer> list = new ArrayList<>();
//        list.add(50);
//        list.add(45);
//        list.add(23);
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        list.add(4);
//
//        System.out.println(list);
//
//        Collections.sort(list);// if you think i am create out own compare logic so not use this
//
//        System.out.println(list);

        // Comparable Interface

        List<Student> stu = new ArrayList<>();

        stu.add(new Student(23, "Aman", 54));
        stu.add(new Student(23, "Abhilesh", 60) );
        stu.add(new Student(23, "Akash", 40) );
        stu.add(new Student(50, "Bharat", 55) );
        stu.add(new Student(14 , "Ankit", 60) );


        System.out.println(stu);

        System.out.println();

//        Collections.sort(stu);
//
//        System.out.println(stu);


        // Comparator interface

        Collections.sort(stu, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {

                if(o1.name == o2.name){

                    return o1.name.compareTo(o2.name);
                }
                return o1.age -o2.age;
            }
        });
        System.out.println(stu);




    }
}
