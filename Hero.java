public class Hero {
String name = "";
Integer idade = 0;
String [] type = {"guerreiro", "mago", "monge", "ninja" };
String[] attack = new String[]{"espada", "magia", "marciais", "shuriken"};

    public Hero(String name, int idade, String[] type) {
        this.name = name;
        this.idade = idade;
        this.type = type;
    }

    public void Attack(String searchHero) {

        for (String heroClass : type) {
            if (heroClass.equals(searchHero)) {
                switch (searchHero) {
                    case "guerreiro":
                        System.out.println("O " + heroClass + " atacou usando espada");
                    break;
                    case "mago":
                        System.out.println("O " + heroClass + " atacou usando magia");
                    break;
                    case "monge":
                        System.out.println("O " + heroClass + " atacou usando artes marciais");
                    break;
                    case "ninja":
                        System.out.println("O " + heroClass + " atacou usando shuriken");
                    break;
                }
                }
            }

        }
    }




