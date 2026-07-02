import java.util.*;
import java.io.*;
class Student
{
    String name;
    int id;
    int age;
    int grade;
    String subject;

    public Student(String name,int id,int age,int grade,String subject)
    {
        this.name=name;
        this.id=id;
        this.age=age;
        this.grade=grade;
        this.subject=subject;
    }
    public String toString()
    {
        return name+" "+id+" "+age+" "+grade+" "+subject;
    }
}

class studentManagementSystem{
    public static void main(String args[])
    {
        ArrayList<Student> students=new ArrayList<>();
        int choice;
        Scanner sc=new Scanner(System.in);
        //Student s1=new Student();
        System.out.println("Student management system week2");
        
        while(true)
        {
            System.out.println("\n1:addStudent\n2:displayAll\n3:searchById\n4:searchByName\n5:updateStudent\n6:deleteStudent\n7:calculateAverage\n8:saveToFile\n9:exit");
            System.out.println("enter your choice");
            choice=sc.nextInt();

            switch(choice)
            {
                case 1:addStudent(students);
                       break;
                case 2:displayAll(students);
                       break;
                case 3:searchById(students);
                       break;
                case 4:searchByName(students);
                       break;
                case 5:updateStudent(students);
                       break;
                case 6:deleteStudent(students);
                       break;
                case 7:calculateAverage(students);
                       break;
                case 8:saveToFile(students);
                       break;
                case 9: System.exit(1);
                
                default:
                    System.out.println("invalid choice");

                    



            }

        }
    }

    static void addStudent(ArrayList<Student> students)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter name of student:");
        String name=sc.nextLine();
        System.out.println("enter id:");
        int id=sc.nextInt();
        System.out.println("enter age");
        int age=sc.nextInt();
        System.out.println("enter grade:");
        int grade=sc.nextInt();
        System.out.println("enter subject:");
        
        String subject=sc.next();
        //sc.nextLine();
        //System.out.print(subject);
        Student s1=new Student(name, id, age, grade, subject);
        students.add(s1);
        

    }
    static void displayAll(ArrayList<Student> students)
    {
        
        if(students.isEmpty())
        {
            System.out.println("no students found");
        }
        else
        {
            System.out.printf("%-15s %-10s %-10s %-10s %-15s\n",
                  "Name", "ID", "Age", "Grade", "Subject");
            
                for(Student s : students)
                {
                    System.out.printf("%-15s %-10d %-10d %-10d %-15s\n",
                                    s.name,
                                    s.id,
                                    s.age,
                                    s.grade,
                                    s.subject);
                }
            
        }

    }
    static void searchById(ArrayList<Student> students)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter id of student");
        int sid=sc.nextInt();
        int flag=0;
        for(Student s:students)
        {
            if(s.id==sid)
            {
                flag=1;
                System.out.println("student found and the details are:\n");
                System.out.println(s);
                break;
            }

        }
        if(flag==0) System.out.println("student not found");

        

    }
    static void searchByName(ArrayList<Student> students)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter name of student");
        String sname=sc.next();
        sc.nextLine();
        int flag=0;
        for(Student s:students)
        {
            if(sname.equalsIgnoreCase(s.name))
            {
                flag=1;
                System.out.println("student found and details are:");
                System.out.println(s);
                break;
            }

        }
        if(flag==0) System.out.println("student not found");


    }
    static void updateStudent(ArrayList<Student> students)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter student id to update:");
        int sid=sc.nextInt();
        boolean flag=false;
        for(Student s:students)
        {
            if(sid==s.id)
            {
                flag=true;
                System.out.println("is old grade and new grade of student same? Y/N");
                char ans=sc.next().charAt(0);
                if(ans=='N')
                {
                    System.out.println("enter new  grade");
                    s.grade=sc.nextInt();
                    
                }
                else
                    System.out.println("no modification required");
                System.out.println("is old subject and new subject same? Y/N");
                char ans2=sc.next().charAt(0);
                if(ans2=='N')
                { 
                    System.out.println("enter new  subject");
                    s.subject=sc.next();
                    sc.nextLine();

                }
                else 
                    System.out.println("no modification required");
                break;


            }
       

        }
        if(!flag) System.out.println("student not found");
        else System.out.println("student updated successfully");
        




    }
    static void deleteStudent(ArrayList<Student> students)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter student id to delete:");
        int deleteid=sc.nextInt();
        boolean flag=false;

        for(Student s:students)
        {
            if(s.id==deleteid)
            {
                students.remove(s);
                flag=true;
                System.out.println("student deleted successfully");
                break;
            }
        }
        if(!flag) System.out.println("student not found");

    }
    static void calculateAverage(ArrayList<Student> students)
    {
        int sum=0;

        for(Student s:students)
        {
            sum+=s.grade;
        }
        if(students.size()!=0)
        {
            float average=(float)sum/students.size();
            System.out.println("average is: "+average);
        }
        else
            System.out.println("no students found to calculate average");
        
    }
    static void saveToFile(ArrayList<Student> students)
    {
        try
        {
            FileWriter fw=new FileWriter("students.txt");
            for(Student s:students)
            {
                fw.write(s.name+" "+s.id+" "+" "+s.age+" "+s.grade+" "+s.subject+"\n");
                
            }
        fw.close();
        System.out.println("data written into the file students.txt");



        }
        catch(FileNotFoundException e)
        {
            System.out.println("input file not found");

        }
        catch(IOException e)
        {
            System.out.println("error while reading or writing");

        }
        

    }
}