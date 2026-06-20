
package levels;

import build.me.up.group.project.Game;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import build.me.up.group.project.GamePanel;
import static build.me.up.group.project.Game.TILES_SIZE;
import gamestates.Playing;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import utilz.LoadSave;

public class LevelManager {
    
    private Game game;
    private BufferedImage levelSprite;
    private BufferedImage hardlevelSprite;
    private BufferedImage expertlevelSprite;
    private List<Raindrop> raindrops;
    private final int MAX_RAINDROPS = 100;
    private List<Snowflake> snowflakes;
    private final int MAX_SNOWFLAKES = 100;
    private List<FireDust> fireDusts;
    private final int MAX_FIRE_DUSTS = 50;
    public LevelManager(Game game){
        this.game = game;
        
       levelSprite = LoadSave.GetSpriteAtlas(LoadSave.EASYLEVEL_ATLAS);
       hardlevelSprite = LoadSave.GetSpriteAtlas(LoadSave.HARDLEVEL_ATLAS);
       expertlevelSprite = LoadSave.GetSpriteAtlas(LoadSave.EXPERTLEVEL_ATLAS);
       raindrops = new ArrayList<>();
       snowflakes = new ArrayList<>();
       fireDusts = new ArrayList<>();
    }
    
  /*  private void importOutsideSprites() {
        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.LEVEL_ATLAS);
        levelSprite = new BufferedImage[48];
        for (int j = 0; j < 4; j++)
            for (int i = 0; i < 12; i++){
                int index = j * 12 + i;
                levelSprite[index] = img.getSubimage(i * 32, j * 32, 32, 32);
            }
    }*/
    public void draw(Graphics g){
        //EASY LEVEL
      if(Playing.Easylevel==true){
      g.drawImage(levelSprite, 0,0, 1248, 672, null);
      if(Playing.level3==true || Playing.level4==true || Playing.level5==true){
          for (Raindrop raindrop : raindrops) {
            g.setColor(raindrop.color);
            g.fillRect((int) raindrop.x, (int) raindrop.y, raindrop.size, raindrop.size);
        }
      }
      //HARD LEVEL
      }else if(Playing.Hardlevel == true){
      g.drawImage(hardlevelSprite, 0,0, 1248, 672, null);
      for (Snowflake snowflake : snowflakes) {
                g.setColor(snowflake.color);
                g.fillRect((int) snowflake.x, (int) snowflake.y, snowflake.size, snowflake.size);
            }
      //EXPERT LEVELS
      }else if(Playing.Expertlevel==true){
      g.drawImage(expertlevelSprite, 0,0, 1248, 672, null);
      for (FireDust firedusts : fireDusts) {
                g.setColor(firedusts.color);
                g.fillRect((int) firedusts.x, (int) firedusts.y, firedusts.size, firedusts.size);
            }
        
      }
    }
 
    public String[] getCurrentQuestion() {
        // Logic to fetch the current question from the level
        //EASY LEVEL
        //LEVEL 1
        if(Playing.level1==true&&Playing.Easylevel==true){
        return new String[] {"     An__________represents an entity in the real "
                       + "\n      world that can be distinctly identified."};
        }else if(Playing.nextlevel1==true&&Playing.Easylevel==true){
            return new String[] {"     A keyword that extends a class. "}; 
        }else if(Playing.nextlevel1_2==true&&Playing.Easylevel==true){
            return new String[] {"     It is a collection of statements that " 
                    + "\n      are group together to perform a operation."};  
        
        //LEVEL 2
        }else if (Playing.level2==true&&Playing.Easylevel==true){
             return new String[] {"          An object that can display either text, an " 
                    + "\n                      image, or both."};            
        }else if(Playing.nextlevel2==true&&Playing.Easylevel==true){
             return new String[] {"             A class in java that has its own " 
                    + "\n                methods and constructors."}; 
        }else if(Playing.nextlevel2_2==true&&Playing.Easylevel==true){
            return new String[] {"       It sets the caption.. "}; 
        
        //LEVEL 3
        }else if (Playing.level3==true&&Playing.Easylevel==true){
            return new String[] {"     It triggers an event when clicked using " 
                    + "\n                         the mouse."}; 
        }else if(Playing.nextlevel3==true&&Playing.Easylevel==true){
            return new String[] {"     One of the benefits of the methods is for:"}; 
        }else if(Playing.nextlevel3_2==true&&Playing.Easylevel==true){
            return new String[] {"     It is a type of user interface that allows user " 
                    + "\n              to interact with electronic devices with images."};  
        
        //LEVEL 4
        } else if (Playing.level4==true&&Playing.Easylevel==true){
            return new String[] {"                           What is the output?\n\n" 
                               + "     public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "        int x = 5, y = 8;\n" +
                                 "        int result = x + y;\n" +
                                 "        System.out.println(\"x + y = ? \" + result)} "
                               + "     }"}; 
        }else if(Playing.nextlevel4==true&&Playing.Easylevel==true){
             return new String[] {"                           What is the output?\n\n" 
                               + "     public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "        int x = 5, y = 8;\n" +
                                 "        int result = x * y;\n" +
                                 "        System.out.println(\"x * y = ? \" + result)} "
                               + "     }"}; 
        }else if(Playing.nextlevel4_2==true&&Playing.Easylevel==true){
             return new String[] {"                           What is the output?\n\n" 
                               + "     public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "        int x = 5, y = 8;\n" +
                                 "        int result = x / y;\n" +
                                 "        System.out.println(\"x / y = ? \" + result)} "
                               + "     }"}; 
            
        //LEVEL 5
        }else if (Playing.level5==true&&Playing.Easylevel==true){
            return new String[] {"                           What is the output?\n\n" 
                               + "     public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "        int x = 5, y = 8, z = 2;\n" +
                                 "        int result = x / y + z;\n" +
                                 "        System.out.println(\"x / y + z = ? \" + result)} "
                               + "     }"}; 
        }else if(Playing.nextlevel5==true&&Playing.Easylevel==true){
            return new String[] {"                           What is the output?\n\n" 
                               + "     public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "        int x = 5, y = 8, z = 2;\n" +
                                 "        int result = x / y * z;\n" +
                                 "        System.out.println(\"x / y * z = ? \" + result)} "
                               + "     }"}; 
        }else if(Playing.nextlevel5_2==true&&Playing.Easylevel==true){
            return new String[] {"                           What is the output?\n\n" 
                               + "     public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "        int x = 5, y = 8, z = 2;\n" +
                                 "        int result = (x + y)/z;\n" +
                                 "        System.out.println(\"(x + y)/z = ? \" + result)} "
                               + "     }"}; 
            
            
            
            
            
         //HARD LEVEL 
         //LEVEL 1 IPT
        }else if (Playing.hlevel1==true&&Playing.Hardlevel==true){
            return new String[] {"       It is established by Sun Microsystems." }; 
        }else if (Playing.h2level1==true&&Playing.Hardlevel==true){
            return new String[] {"       It is defined as data about data." }; 
        }else if (Playing.h3level1==true&&Playing.Hardlevel==true){
            return new String[] {"       What is not example of Metadata." }; 
        }else if (Playing.h4level1==true&&Playing.Hardlevel==true){
            return new String[] {"       How many bits are considered as one byte?" }; 
        }
        //LEVEL 2 IPT
        else if (Playing.hlevel2==true&&Playing.Hardlevel==true){
            return new String[] {"       Used to identify a particular process "
                               + "\n                executing in device." }; 
        }else if (Playing.h2level2==true&&Playing.Hardlevel==true){
            return new String[] {"       This symbol signifies an end statement in"
                               + "\n                  JavaScript." }; 
        }else if (Playing.h3level2==true&&Playing.Hardlevel==true){
            return new String[] {"       It is also known as “Spaghetti Integration." }; 
        }else if (Playing.h4level2==true&&Playing.Hardlevel==true){
            return new String[] {"       Used to identify particular device in the "
                               + "\n                    network." }; 
        
        //LEVEL 3 IPT
        }else if (Playing.hlevel3==true&&Playing.Hardlevel==true){
            return new String[] {"         What symbol is used in ID selector. "}; 
        }else if (Playing.h2level3==true&&Playing.Hardlevel==true){
            return new String[] {"         It is a protocol based pm XML to access Web "
                               + "\n                 services over HTTP. "};             
        }else if (Playing.h3level3==true&&Playing.Hardlevel==true){
            return new String[] {"   It simply informs the client what the web "
                               + "\n                  services is doing. "}; 
        }else if (Playing.h4level3==true&&Playing.Hardlevel==true){
            return new String[] {"   It could only be used with a Java Virtual "
                               + "\n                       Machine "}; 
        }
        //LEVEL 4 IPT
        else if (Playing.hlevel4==true&&Playing.Hardlevel==true){
            return new String[] {"   What is the syntax of inserting single "
                               + "\n                      line comment? "}; 
        }else if (Playing.h2level4==true&&Playing.Hardlevel==true){
            return new String[] {"   XML tags is enclosed of what symbol? "};             
        }else if (Playing.h3level4==true&&Playing.Hardlevel==true){
            return new String[] {"   A language commonly used for scripting web pages."}; 
        }else if (Playing.h4level4==true&&Playing.Hardlevel==true){
            return new String[] {"   Which protocol is commonly used for real-time voice"
                               + "\n    and video communication over the internet? "}; 
        }
        //LEVEL 5 DSA
        else if (Playing.hlevel5==true&&Playing.Hardlevel==true){
            return new String[] {"   A queue follows _______ "}; 
        }else if (Playing.h2level5==true&&Playing.Hardlevel==true){
            return new String[] {"   A stack follows _______ "};             
        }else if (Playing.h3level5==true&&Playing.Hardlevel==true){
            return new String[] {"   What is the symbol of deconstructor "}; 
        }else if (Playing.h4level5==true&&Playing.Hardlevel==true){
            return new String[] {"   It is known as variables inside a class."}; 
        }
        //LEVEL 6
        else if (Playing.hlevel6==true&&Playing.Hardlevel==true){
            return new String[] {"   It is a set of finite instructions written in order."}; 
        }else if (Playing.h2level6==true&&Playing.Hardlevel==true){
            return new String[] {"   Data and functions are accessible inside of the "
                               + "\n       class only. "};             
        }else if (Playing.h3level6==true&&Playing.Hardlevel==true){
            return new String[] {"   Data and functions are accessible inside and outside"
                               + "\n       the class."}; 
        }else if (Playing.h4level6==true&&Playing.Hardlevel==true){
            return new String[] {"   Which of the following is not a Primitive Data \n"
                               + "          Structure "}; 
        }
        //LEVEL 7
        else if (Playing.hlevel7==true&&Playing.Hardlevel==true){
            return new String[] {"   Which of the following is non-linear data structure?"}; 
        }else if (Playing.h2level7==true&&Playing.Hardlevel==true){
            return new String[] {"   Which of the following is linear data structure?"};             
        }else if (Playing.h3level7==true&&Playing.Hardlevel==true){
            return new String[] {"   What will happen to the variable top if you use pop"
                               + "\n       function? "}; 
        }else if (Playing.h4level7==true&&Playing.Hardlevel==true){
            return new String[] {"   What will happen to the variable top if you use push"
                               + "\n       function?"}; 
        
        
            
            
            
        //EXPERT LEVELS
        //LEVEL 1
        }else if (Playing.elevel1==true&&Playing.Expertlevel==true){
            return new String[] {"         It returns the greater of two values."}; 
        }else if (Playing.e2level1==true&&Playing.Expertlevel==true){
            return new String[] {"         It is a constant value that appears\n"
                               + "            directly in the program."}; 
        }else if (Playing.e3level1==true&&Playing.Expertlevel==true){
            return new String[] {"         It returns the largest integer less\n "
                    +            "           than or equal to a given number."}; 
        }else if (Playing.e4level1==true&&Playing.Expertlevel==true){
            return new String[] {"         String type that returns the number of string."};          
        }else if (Playing.e5level1==true&&Playing.Expertlevel==true){
            return new String[] {"         It translates the entire source code into\n"
                               + "                 a machine-code file."}; 
        
        
        //LEVEL 2
         }else if (Playing.elevel2==true&&Playing.Expertlevel==true){
            return new String[] {"         It is a little program meant to be run on the \n"
                               + "                       Internet."}; 
        }else if (Playing.e2level2==true&&Playing.Expertlevel==true){
            return new String[] {"         Java applications are typically compiled to \n "
                               + "                bytecode that can run on any?"}; 
        }else if (Playing.e3level2==true&&Playing.Expertlevel==true){
            return new String[] {"         It used to terminate a for, while or do-while \n"
                               + "                           loop."}; 
        }else if (Playing.e4level2==true&&Playing.Expertlevel==true){
            return new String[] {"         The class who will inherit the public variables \n"
                               + "                     and methods."};          
        }else if (Playing.e5level2==true&&Playing.Expertlevel==true){
            return new String[] {"         The class where we will inherit the public variables \n"
                               + "                    and methods."};
            
        //LEVEL 3
        }else if (Playing.elevel3==true&&Playing.Expertlevel==true){
            return new String[] {"         In Java, how many superclasses can your\n "
                               + "                inherited subclass have?"}; 
        }else if (Playing.e2level3==true&&Playing.Expertlevel==true){
            return new String[] {"         The behavior of an object is defined by \n"
                               + "                  a set of _________"}; 
        }else if (Playing.e3level3==true&&Playing.Expertlevel==true){
            return new String[] {"         Universal language for accessing relational \n"
                               + "                    database systems."}; 
        }else if (Playing.e4level3==true&&Playing.Expertlevel==true){
            return new String[] {"         Which SQL command is used to retrieve data \n"
                               + "                      from a database?"};          
        }else if (Playing.e5level3==true&&Playing.Expertlevel==true){
            return new String[] {"         Which SQL command is used to remove data \n"
                               + "                       from a database?"};
            
        //LEVEL 4    
        }else if (Playing.elevel4==true&&Playing.Expertlevel==true){
            return new String[] {"         What is the term used for a group of related \n"
                               + "                  data items stored together?"}; 
        }else if (Playing.e2level4==true&&Playing.Expertlevel==true){
            return new String[] {"         What does the \"C\" in CRUD stand for?"}; 
        }else if (Playing.e3level4==true&&Playing.Expertlevel==true){
            return new String[] {"         In CRUD operations, which action corresponds to \n"
                               + "                           \"R\"?"}; 
        }else if (Playing.e4level4==true&&Playing.Expertlevel==true){
            return new String[] {"        Which database operation involves updating existing \n"
                               + "                          data?"};          
        }else if (Playing.e5level4==true&&Playing.Expertlevel==true){
            return new String[] {"        Which term best describes the action represented by \n"
                               + "                     the \"D\" in CRUD?"};
           
         //LEVEL 5    
        }else if (Playing.elevel5==true&&Playing.Expertlevel==true){
            return new String[] {"           public class LogicExample {\n" +
                                 "      public static void main(String[] args) {\n" +
                                 "          int x = 10, y = 5;\n" +
                                 "          boolean result = (x > y) && (x != y);\n" +
                                 "\n" +
                                 "          System.out.println(result);}}"}; 
        }else if (Playing.e2level5==true&&Playing.Expertlevel==true){
            return new String[] {"           public class StringLogicExample {\n" +
                                 "      public static void main(String[] args) {\n" +
                                 "        String str1 = \"hello\", str2 = \"world\";\n" +
                                 "        boolean result = str1.equals(\"hello\") || str2.equals\n"
                               + "          (\"world\");\n" +
                                 "\n" +
                                 "          System.out.println(result); }}"}; 
        }else if (Playing.e3level5==true&&Playing.Expertlevel==true){
            return new String[] {"         class Animal {\n" +
                                 "      protected String sound = \"Roar\";\n" +
                                 "      }\n" +
                                 "      class Lion extends Animal {\n" +
                                 "      public static void main(String[] args) {\n" +
                                 "          Lion lion = new Lion();\n" +
                                 "          System.out.println(lion.sound); }}"}; 
        }else if (Playing.e4level5==true&&Playing.Expertlevel==true){
            return new String[] { "          class A {\n" +
                                  "      protected float num = 10;\n" +
                                  "      }\n" +
                                  "     class B extends A {\n" +
                                  "         public static void main(String[] args) {\n" +
                                  "         B obj = new B();\n" +
                                  "         System.out.println(obj.num);  }}"};          
        }else if (Playing.e5level5==true&&Playing.Expertlevel==true){
            return new String[] {"          class Greet {\n" +
                                 "       protected String message = \"Hello\";\n" +
                                 "       }\n" +
                                 "      class Hello extends Greet {\n" +
                                 "           public static void main(String[] args) {\n" +
                                 "           Hello hi = new Hello();\n" +
                                 "           System.out.println(hi.message); }}"};
         
        //LEVEL 6  
        }else if (Playing.elevel6==true&&Playing.Expertlevel==true){
            return new String[] {"  String str1 = \"hello\", str2 = \"world\";\n" +
                                 "   boolean result = str1.equals(\"hello\")\n"
                               + "    || str2.equals(\"world\");\n" +
                                 "   if (result) {\n" +
                                 "   System.out.println(\"Hello or world is found!\");\n" +
                                 "   }else {System.out.println\n" +
                                 "      \"Neither hello nor world is found.\");}"}; 
        }else if (Playing.e2level6==true&&Playing.Expertlevel==true){
            return new String[] {"          String str1 = \"apple\";\n" +
                                 "       String str2 = \"banana\";\n" +
                                 "       boolean result = !str1.equals(\"apple\");\n" +
                                 "\n" +
                                 "        System.out.println(result);"}; 
        }else if (Playing.e3level6==true&&Playing.Expertlevel==true){
            return new String[] {"         public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        int x = 5;\n" +
                                 "        int y = 3;\n" +
                                 "        ________ result = (x > y) ? x : y;\n" +
                                 "\n" +
                                 "        System.out.println(result); }}"}; 
        }else if (Playing.e4level6==true&&Playing.Expertlevel==true){
            return new String[] {"        public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        int a = 10 , b = 5;\n" +
                                 "\n" +
                                 "        int result = ________;\n" +
                                 "\n" +
                                 "        System.out.println(result); }}"};          
        }else if (Playing.e5level6==true&&Playing.Expertlevel==true){
            return new String[] {"       public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        String str1 = \"Hello\";\n" +
                                 "        String str2 = \"World\";\n" +
                                 "        String result = str1 + ________;\n" +
                                 "\n" +
                                 "        System.out.println(result);  }}"};
            
        //LEVEL 7    
        }else if (Playing.elevel7==true&&Playing.Expertlevel==true){
            return new String[] {"    public class Main {\n" +
                                 "      public static void main(String[] args) {\n" +
                                 "        String dish1 = \"Pizza\";\n" +
                                 "        String dish2 = \"Burger\";\n" +
                                 "        String favouriteDish = dish2;\n" +
                                 "        System.out.println(\"My favourite dish is \"\n "
                               + "        + favouriteDish + \".\");  }}"}; 
        }else if (Playing.e2level7==true&&Playing.Expertlevel==true){
            return new String[] {"         public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        String str1 = \"Hi\" , str2 = \"World\";\n" +
                                 "        System.out.println(str1 + \" \" + str2);\n" +
                                 "    }}"}; 
        }else if (Playing.e3level7==true&&Playing.Expertlevel==true){
            return new String[] {"         public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        int x = 5, y = 5;\n" +
                                 "        System.out.println(x + y);\n" +
                                 "    }}"}; 
        }else if (Playing.e4level7==true&&Playing.Expertlevel==true){
            return new String[] {"       public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        String name = \"Alice\";\n" +
                                 "        int age = 20;\n" +
                                 "        String result = \" age: \" + age;\n" +
                                 "        System.out.println(result);   }}"};          
        }else if (Playing.e5level7==true&&Playing.Expertlevel==true){
            return new String[] {"           public class Main {\n" +
                                 "      public static void main(String[] args) {\n" +
                                 "      int a = 15, b = 7;\n" +
                                 "      boolean result = (a % b == 0) && (a > b);\n" +
                                 "\n" +
                                 "      System.out.println(result);   }}"};
            
         //LEVEL 8   
        }else if (Playing.elevel8==true&&Playing.Expertlevel==true){
            return new String[] {"         public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        String str = \"Hello\";\n" +
                                 "        boolean result = str.startsWith(\"He\n "
                    + "                   && str.endsWith(\"lo\");\n" +
                                 "\n" +
                                 "        System.out.println(result);  }}"}; 
        }else if (Playing.e2level8==true&&Playing.Expertlevel==true){
            return new String[] {"           public class Main {\n" +
                                 "       public static void main(String[] args) {\n" +
                                 "       int x = 8;\n" +
                                 "       int y = 3;\n" +
                                 "       boolean result = (x < 10) || (y > 5);\n" +
                                 "\n" +
                                 "       System.out.println(result); }}"}; 
        }else if (Playing.e3level8==true&&Playing.Expertlevel==true){
            return new String[] {"         public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "        String str1 = \"cat\";\n" +
                                 "        String str2 = \"dog\";\n" +
                                 "        boolean result = str1.equalsIgnoreCase(\"Cat\")\n" +
                                 "        && str2.equalsIgnoreCase(\"Dog\");\n" +
                                 "        System.out.println(result);    }}"}; 
        }else if (Playing.e4level8==true&&Playing.Expertlevel==true){
            return new String[] {"           public class Main {\n" +
                                 "       public static void main(String[] args) {\n" +
                                 "       int x = 10, int y = 5;\n" +
                                 "       boolean result = (x >= y) && !(x < y);\n" +
                                 "\n" +
                                 "       System.out.println(result); }}"};          
        }else if (Playing.e5level8==true&&Playing.Expertlevel==true){
            return new String[] {"           public class Main {\n" +
                                 "       public static void main(String[] args) {\n" +
                                 "       int a = 20, b = 15;\n" +
                                 "       boolean result = (a != b) || (a == b);\n" +
                                 "\n" +
                                 "       System.out.println(result);   }}"};
            
         //LEVEL 9
        }else if (Playing.elevel9==true&&Playing.Expertlevel==true){
            return new String[] {"         public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        String str = \"hello\";\n" +
                                 "        boolean result = str.contains(\"ll\") && str.contains\n"
                               + "          (\"he\");" +
                                 "\n" +
                                 "        System.out.println(result);\n" +
                                 "    }}"}; 
        }else if (Playing.e2level9==true&&Playing.Expertlevel==true){
            return new String[] {"            public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "     int x = 12, y = 8;\n" +
                                 "     boolean result = (x % 4 == 0) && (y % 4 == 0);\n" +
                                 "\n" +
                                 "      System.out.println(result);\n" +
                                 "     }}"}; 
        }else if (Playing.e3level9==true&&Playing.Expertlevel==true){
            return new String[] {"         public class Main {\n" +
                                 "    public static void main(String[] args) {\n" +
                                 "        String str1 = \"apple\", str2 = \"banana\";\n" +
                                 "        boolean result = str1.compareTo(str2) < 0;\n" +
                                 "\n" +
                                 "        System.out.println(result);\n" +
                                 "    }}"}; 
        }else if (Playing.e4level9==true&&Playing.Expertlevel==true){
            return new String[] {"            public class Main {\n" +
                                 "     public static void main(String[] args) {\n" +
                                 "     int x = 10, y = 20;\n" +
                                 "     boolean result = (x * 2 == y) && (x > 5);\n" +
                                 "\n" +
                                 "     System.out.println(result);\n" +
                                 "     }}"};          
        }else if (Playing.e5level9==true&&Playing.Expertlevel==true){
            return new String[] {"            public class Main {\n" +
                                 "      public static void main(String[] args) {\n" +
                                 "      int x = 5, y = 3;\n" +
                                 "      int result = (x > y) ? x : y;\n" +
                                 "\n" +
                                 "       System.out.println(result);\n" +
                                 "       }}"};
            
        //LEVEL 10
        }else if (Playing.elevel10==true&&Playing.Expertlevel==true){
            return new String[] {"                public class Main {\n" +
                                 "          public static void main(String[] args) {\n" +
                                 "          String str = \"hello\";\n" +
                                 "          String result = str.toUpperCase();\n" +
                                 "\n" +
                                 "          System.out.println(result);\n" +
                                 "          }}"}; 
        }else if (Playing.e2level10==true&&Playing.Expertlevel==true){
            return new String[] {"           public class Main {\n" +
                                 "      public static void main(String[] args) {\n" +
                                 "          String str1 = \"hello\", str2 = \"world\";\n" +
                                 "          boolean result = str1.equalsIgnoreCase(\"Hello\")\n" +
                                 "          || str2.equalsIgnoreCase(\"World\");\n" +
                                 "\n" +
                                 "          System.out.println(result); }} "}; 
        }else if (Playing.e3level10==true&&Playing.Expertlevel==true){
            return new String[] {"           public class Main {\n" +
                                 "      public static void main(String[] args) {\n" +
                                 "          int a = 12, b = 5;\n" +
                                 "          double result = (double) a / b;\n" +
                                 "\n" +
                                 "          System.out.println(result);\n" +
                                 "       }}"}; 
        }else if (Playing.e4level10==true&&Playing.Expertlevel==true){
            return new String[] {"            public class Main {\n" +
                                 "        public static void main(String[] args) {\n" +
                                 "        String str = \"hello\";\n" +
                                 "        String result = str.substring(2, 4);\n"
                              +  "        System.out.println(result);\n" +
                                 "        }}"};          
        }else if (Playing.e5level10==true&&Playing.Expertlevel==true){
            return new String[] {"            public class Main {\n" +
                                 "        public static void main(String[] args) {\n" +
                                 "        int a = 25, b = 10;\n" +
                                 "        boolean result = (a % b == 0) && (a > b);\n"
                               + "        System.out.println(result);\n" +
                                 "        }}"};
            
        }return  new String[] {" "};
    }

   /* public String[] getCurrentChoices() {
        // Logic to fetch the current choices from the level
        return new String[]{"Entity", "Object"};
    }*/
    public void update(){
        for (Raindrop raindrop : raindrops) {
            raindrop.update();
        }
        for (Snowflake snowflake : snowflakes) {
            snowflake.update();
        }
        for (FireDust fireDust : fireDusts) {
        fireDust.update();
        }
        if (raindrops.size() < MAX_RAINDROPS && Playing.level3 == true) {
            addRaindrop();
        }
        if (raindrops.size() < MAX_RAINDROPS && Playing.level4 == true) {
            addRaindrop();
        }
        if (raindrops.size() < MAX_RAINDROPS && Playing.level5 == true) {
            addRaindrop();
        }
        if (snowflakes.size() < MAX_SNOWFLAKES && Playing.Hardlevel==true) {
            addSnowflake();
        }
        if (fireDusts.size() < MAX_FIRE_DUSTS && Playing.Expertlevel == true) {
        addFireDust();
    }
    }
     private void addSnowflake() {
        // Generate random position for new snowflake
        Random random = new Random();
        float x = random.nextInt(Game.GAME_WIDTH);
        float y = random.nextInt(Game.GAME_HEIGHT);

        // Create and add new snowflake
        Snowflake newSnowflake = new Snowflake(x, y);
        snowflakes.add(newSnowflake);
    }
     private void addRaindrop() {
        // Generate random position for new raindrop
        Random random = new Random();
        float x = random.nextInt(Game.GAME_WIDTH);
        float y = random.nextInt(Game.GAME_HEIGHT);

        // Create and add new raindrop
        Raindrop newRaindrop = new Raindrop(x, y);
        raindrops.add(newRaindrop);
    }
     private void addFireDust() {
    // Generate random position for new fire dust
    Random random = new Random();
    float x = random.nextInt(Game.GAME_WIDTH);
    float y = Game.GAME_HEIGHT; // Start fire dusts from bottom of the screen

    // Create and add new fire dust
    FireDust newFireDust = new FireDust(x, y);
    fireDusts.add(newFireDust);
}
   public void reset() {
    //EasyLevels
    Playing.Easylevel = false;
    Playing.Hardlevel = false;
    Playing.Expertlevel = false;
    
    
    //Level1
    Playing.level1 = false;
    Playing.nextlevel1 = false;
    Playing.nextlevel1_2 = false;
    //Level2
    Playing.level2 = false;
     Playing.nextlevel2 = false;
    Playing.nextlevel2_2 = false;
    //LEVEL 3
    Playing.level3 = false;
    Playing.nextlevel3 = false;
    Playing.nextlevel3_2 = false;
    //LEVEL 4
    Playing.level4 = false;
     Playing.nextlevel4 = false;
    Playing.nextlevel4_2 = false;
    //LEVEL 5
    Playing.level5 = false;
    Playing.nextlevel5 = false;
    Playing.nextlevel5_2 = false;
    
    //HardLevels
    //LEVEL 1
    Playing.hlevel1 = false;
    Playing.h2level1 = false;
    Playing.h3level1 = false;
    Playing.h4level1 = false;
    //LEVEL 2
    Playing.hlevel2 = false;
    Playing.h2level2 = false;
    Playing.h3level2 = false;
    Playing.h4level2 = false;
    //LEVEL 3
    Playing.hlevel3 = false;
    Playing.h2level3 = false;
    Playing.h3level3 = false;
    Playing.h4level3 = false;
    //LEVEL 4
    Playing.hlevel4 = false;
    Playing.h2level4 = false;
    Playing.h3level4 = false;
    Playing.h4level4 = false;
    //LEVEL 5 
    Playing.hlevel5 = false;
    Playing.h2level5 = false;
    Playing.h3level5 = false;
    Playing.h4level5 = false;
    //LEVEL 6
    Playing.hlevel6 = false;
    Playing.h2level6 = false;
    Playing.h3level6 = false;
    Playing.h4level6 = false;
    //LEVEL 7
    Playing.hlevel7 = false;
    Playing.h2level7 = false;
    Playing.h3level7 = false;
    Playing.h4level7 = false;
    
    //EXPERT LEVELS
    
    //LEVEL 1
    Playing.elevel1 = false;
    Playing.e2level1 = false;
    Playing.e3level1 = false;
    Playing.e4level1 = false;
    Playing.e5level1 = false;
  
    //LEVEL 2
    Playing.elevel2 = false;
    Playing.e2level2 = false;
    Playing.e3level2 = false;
    Playing.e4level2 = false;
    Playing.e5level2 = false;
   
    //LEVEL 3
    Playing.elevel3 = false;
    Playing.e2level3 = false;
    Playing.e3level3 = false;
    Playing.e4level3 = false;
    Playing.e5level3 = false;
   
    //LEVEL 4
    Playing.elevel4 = false;
    Playing.e2level4 = false;
    Playing.e3level4 = false;
    Playing.e4level4 = false;
    Playing.e5level4 = false;
   
    //LEVEL 5
    Playing.elevel5 = false;
    Playing.e2level5 = false;
    Playing.e3level5 = false;
    Playing.e4level5 = false;
    Playing.e5level5 = false;
   
    //LEVEL 6
    Playing.elevel6 = false;
    Playing.e2level6 = false;
    Playing.e3level6 = false;
    Playing.e4level6 = false;
    Playing.e5level6 = false;
  
    //LEVEL 7
    Playing.elevel7 = false;
    Playing.e2level7 = false;
    Playing.e3level7 = false;
    Playing.e4level7 = false;
    Playing.e5level7 = false;
  
    //LEVEL 8
    Playing.elevel8 = false;
    Playing.e2level8 = false;
    Playing.e3level8 = false;
    Playing.e4level8 = false;
    Playing.e5level8 = false;
   
    //LEVEL 9
    Playing.elevel9 = false;
    Playing.e2level9 = false;
    Playing.e3level9 = false;
    Playing.e4level9 = false;
    Playing.e5level9 = false;
   
    //LEVEL 10
    Playing.elevel10 = false;
    Playing.e2level10 = false;
    Playing.e3level10 = false;
    Playing.e4level10 = false;
    Playing.e5level10 = false;
  
    }
}


