
    void main() {

        ArrayList<Integer> idades = new ArrayList<>();

        System.out.println("Bem-vindo ao AgeAnalyzer!\n" +
                "\n" +
                "Este programa calcula sua idade com base na sua data de nascimento.\n" +
                "Ele considera o ano atual e verifica se seu aniversário já aconteceu ou ainda vai acontecer este ano, garantindo um cálculo mais preciso da sua idade.\n");

        Scanner CadastroUsuario = new Scanner(System.in);

        System.out.println("Para acessar os recursos, primeiro vamos precisar te cadastrar");

        System.out.println("Digite seu nome e sobrenome:");
        String nome = CadastroUsuario.nextLine();

        Scanner confirmacaoUsuario = new Scanner(System.in);

        System.out.println("Seu nome foi digitado corretamente? (S/N)");
        String confirmacao = confirmacaoUsuario.next();

        if (confirmacao.equalsIgnoreCase("N")){

            System.out.println("Digite o nome e sobrenome corretamente: ");
            nome = CadastroUsuario.nextLine();
        }

        else if (confirmacao.equalsIgnoreCase("S")) {
            System.out.print("Certo! Vamos seguir...");
        }

        else {}

        Scanner caluloIdade = new Scanner(System.in);

        System.out.println("Digite o dia atual: ");
        int diaAtual = caluloIdade.nextInt();

        System.out.println("Digite o dia de nascimento: ");
        int diaNascimento = caluloIdade.nextInt();

        System.out.println("Digite o mês atual: ");
        int mesAtual = caluloIdade.nextInt();

        System.out.println("Digite o mês de nascimento: ");
        int mesNascimento = caluloIdade.nextInt();

        System.out.println("Digite o Ano Atual: ");
        int anoAtual = caluloIdade.nextInt();

        System.out.println("Digite o Ano de Nascimento: ");
        int anoNascimento = caluloIdade.nextInt();

        int resultado = (anoAtual - anoNascimento);


        if (mesAtual < mesNascimento ||
                (mesAtual == mesNascimento && diaAtual < diaNascimento)) {

            resultado = resultado - 1;
        }

        idades.add(resultado);

        System.out.println("Sua idade é: " + resultado);
        System.out.println("Lista de idades salvas: " + idades);




    }

