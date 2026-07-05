import static java.lang.Character.toUpperCase;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.




    List <String> aprovados = Arrays.asList("Luiz", "Gabriel");

    System.out.println("Foma comum");

    for(String nome: aprovados){

        System.out.println(nome);

    }


    System.out.println("Lambda01");


    aprovados.forEach(nome -> System.out.println(nome + " lambda"));

    System.out.println("Method reference");

    aprovados.forEach(System.out::println);


    Predicate<Nome> isName = name-> "Ana".equals(name.getName());
    Nome name = new Nome ("Ana");


    System.out.println(isName.test(name));


    Consumer<Nome> imprimir = N ->System.out.println(N.name);
    imprimir.accept(name);




    List <String> approve = Arrays.asList("Luiz", "Marcos","Ana");
    System.out.println("Usado for Each trad");
    for ( String nome: approve){
        System.out.println(nome);
    }



    System.out.println("Iterator em action");

    Iterator<String> it = approve.iterator();

    while (it.hasNext()){
        System.out.println(it.next());
    }

    System.out.println("Stream");

    Stream<String> st = aprovados.stream();


    st.forEach(System.out::println);



    Consumer<String> print = System.out::print;

    List<String> marcas= Arrays.asList ("BMW", "AuDi","Honda");

    marcas.stream().map(m ->m.toUpperCase()).forEach(print);

    UnaryOperator<String> maiscula = n ->n.toUpperCase();
    UnaryOperator<String> primeiraLetra = n ->n.charAt(0) + "";
    UnaryOperator<String> grito = n->n+"!!!!";


    System.out.println(maiscula.andThen(primeiraLetra).andThen(grito).apply("fiat"));


    System.out.println("Usando composiçao");


    marcas.stream()
            .map(maiscula)
            .map(primeiraLetra)
            .map(grito)
            .forEach(print);







}
