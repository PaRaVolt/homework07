package ru.java.education.homework;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    private static final ArrayList<Person> buyers_ = new ArrayList<>();
    private static final ArrayList<DiscountProduct> products_ = new ArrayList<>();

    public static void main(String[] args) {

        Scanner src = new Scanner(System.in);

        //Вводим покупателей
        add_buyers(src);

        if(!buyers_.isEmpty())
        {
            //Вводим товары
            add_products(src);

            if(!products_.isEmpty())
            {
                System.out.println("Наполняем корзины:");
                //Заполняем корзины
                shoping(src);

                System.out.println();
                System.out.println("Отчёт:");
                //отчёт
                show_report();
            }
        }

        src.close();
    }

    private static void add_buyers(Scanner src) {
        System.out.println("Заводим покупателей:");

        String str = src.nextLine();

        String[] persons = str.split(";");
        for (String pr : persons)
        {
            String[] mass = pr.trim().split("=");
            if (mass.length > 1) {
                String name = mass[0].trim();
                if (name.length() >= 3) {
                    System.out.println("Имя покупателя: " + name);
                    Person p = new Person(name);
                    double sum = Double.parseDouble(mass[1].trim());
                    System.out.println("Кошелёк: " + sum);
                    if (sum < 0) {
                        System.out.print(sum + " - ");
                        System.out.println("Деньги не могут быть отрицательными");
                        System.out.println("Пользователь не заведён");
                    } else {
                        boolean fl = true;
                        for (Person person : buyers_) {
                            if (p.equals(person)) {
                                fl = false;
                                person.setSum(sum);
                                break;
                            }
                        }
                        if (fl) {
                            p.setSum(sum);
                            buyers_.add(p);
                        }
                    }
                } else {
                    if (name.isEmpty()) {
                        System.out.println("Имя не может быть пустым");
                        System.out.println("Пользователь не заведён");
                    } else {
                        System.out.print(name + " - ");
                        System.out.println("Имя не может быть короче 3 символов");
                        System.out.println("Пользователь не заведён");
                    }
                }
            } else {
                System.out.println("Не указан размер кошелька покупателя");
            }
        }

        System.out.println("Всего заведено покупателей: " + buyers_.size());
        System.out.println();
    }

    private static void add_products(Scanner src)
    {
        System.out.println("Заводим товары:");
        String str = src.nextLine();

        String[] products = str.split(";");
        for (String prod : products)
        {
            String[] mass = prod.trim().split("=");
            if(mass.length > 1)
            {
                String name = mass[0].trim();
                if(!name.isEmpty())
                {
                    System.out.println("Название товара: " + name);
                    double sum = Double.parseDouble(mass[1].trim());
                    System.out.println("Цена: " + sum);
                    if(sum > 0)
                    {
                        DiscountProduct p = new DiscountProduct(name, sum);
                        boolean fl = true;
                        for(DiscountProduct pr : products_)
                        {
                            if(p.equals(pr))
                            {
                                pr.setCost(sum);
                                fl = false;
                                break;
                            }
                        }
                        if(fl)
                        {
                            products_.add(p);
                        }
                    }
                    else {
                        System.out.println("Стоимость должна быть больше 0");
                    }
                }
                else {
                    System.out.println("Имя не может быть короче 3 символов");
                }
            }
            else {
                System.out.println("Товар не указан корректно");
            }
        }

        System.out.println("Всего заведено товаров: " + products_.size());
        System.out.println();
    }

    private static void shoping(Scanner src)
    {
        int i,ic,j,jc;
        while(src.hasNext())
        {
            String str = src.nextLine();
            if(str.equals("END")){
                break;
            }
            else {
                if(str.isEmpty()) continue;

                String[] mass = str.split("-");
                if(mass.length > 1)
                {
                    String buyer_name = mass[0].trim();
                    String product_name = mass[1].trim();
                    if(!buyer_name.isEmpty() && !product_name.isEmpty())
                    {
                        ic = buyers_.size();
                        jc = products_.size();
                        for(i=0;i<ic;i++)
                        {
                            if(buyer_name.equals(buyers_.get(i).getName()))
                            {
                                break;
                            }
                        }
                        for(j=0;j<jc;j++)
                        {
                            if(product_name.equals(products_.get(j).getName()))
                            {
                                break;
                            }
                        }

                        if(i < ic && j < jc)
                        {
                            if(buyers_.get(i).getSum() >= products_.get(j).getCost())
                            {
                                buyers_.get(i).addProduct(products_.get(j));

                                System.out.print(buyers_.get(i).getName());
                                if(!buyers_.get(i).getGender())
                                {
                                    System.out.print(" купил ");
                                }
                                else {
                                    System.out.print(" купила ");
                                }
                                System.out.println(products_.get(j).getName());
                                System.out.println("Остаток в кошельке: " + buyers_.get(i).getSum());
                            }
                            else {
                                System.out.println(buyers_.get(i).getName() + " не может позволить себе " + products_.get(j).getName());
                            }
                        }
                        else {
                            if(i >= ic)
                            {
                                System.out.println(buyer_name + " отсутствует в списках покупателей");
                            }
                            if(j >= jc)
                            {
                                System.out.println(product_name + " отсутствует в списках товаров");
                            }
                        }
                    }
                    else {
                        System.out.println("Имя не может быть короче 3 символов");
                    }
                }
                else {
                    System.out.println("Товар не указан корректно");
                }
            }
        }
    }

    private static void show_report()
    {
        for (Person person : buyers_)
        {
            System.out.print(person.getName() + " - ");

            if(person.getProducts().isEmpty())
            {
                System.out.println("Ничего не куплено");
            }
            else {
                boolean first = true;
                for(Product product : person.getProducts())
                {
                    if(first) first = false;
                    else {
                        System.out.print(", ");
                    }
                    System.out.print(product.getName());
                }
                System.out.println();
            }
        }
    }
}