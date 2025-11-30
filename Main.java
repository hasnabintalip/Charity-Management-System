package volunteerproject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        VolunteerManager manager = new VolunteerManager();

        while (true) {

            System.out.println("\n--- نظام إدارة المتطوعين ---");
            System.out.println("1- إضافة متطوع");
            System.out.println("2- البحث عن متطوع (بالإنجليزي فقط)");
            System.out.println("3- حذف متطوع (بالإنجليزي فقط)");
            System.out.println("4- تعديل متطوع");
            System.out.println("5- عرض جميع المتطوعين");
            System.out.println("6- خروج");
            System.out.print("اختر: ");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (Exception e) {
                System.out.println("خيار غير صالح.");
                continue;
            }

            if (choice == 1) {
                System.out.print("أدخل اسم المتطوع: ");
                String name = input.nextLine();

                System.out.print("أدخل رقم التواصل: ");
                String phone = input.nextLine();

                manager.addVolunteer(name, phone);
                System.out.println("تمت إضافة المتطوع بنجاح.");

            } else if (choice == 2) {
                System.out.print("أدخل الاسم المراد البحث عنه (بالإنجليزي فقط): ");
                String name = input.nextLine();

                Volunteer v = manager.searchVolunteer(name);

                if (v != null) System.out.println(v);
                else System.out.println("المتطوع غير موجود.");

            } else if (choice == 3) {
                System.out.print("أدخل الاسم المراد حذفه (بالإنجليزي فقط): ");
                String name = input.nextLine();

                boolean removed = manager.deleteVolunteer(name);
                if (removed) System.out.println("تم حذف المتطوع.");
                else System.out.println("المتطوع غير موجود.");

            } else if (choice == 4) {

                System.out.print("أدخل اسم المتطوع المراد تعديله: ");
                String name = input.nextLine();

                System.out.println("ماذا تريد أن تعدل؟");
                System.out.println("N - تعديل الاسم");
                System.out.println("P - تعديل رقم التواصل");
                System.out.print("اختر: ");
                String opt = input.nextLine();

                System.out.print("أدخل القيمة الجديدة: ");
                String newValue = input.nextLine();

                boolean done = manager.editVolunteer(name, opt, newValue);

                if (done) System.out.println("تم التعديل بنجاح.");
                else System.out.println("فشل التعديل. تأكد من الاسم أو خيار التعديل.");

            } else if (choice == 5) {
                manager.listVolunteers();

            } else if (choice == 6) {
                System.out.println("تم الخروج.");
                break;

            } else {
                System.out.println("خيار غير صحيح.");
            }
        }

        input.close();
    }
}