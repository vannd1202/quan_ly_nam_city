import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Main main = new Main();
        boolean exits = true;
        List<String>list_city = new ArrayList<>();
        do {

           String chooice = main.menu_manage();
            switch (chooice){
                case "1":
                    // thêm mơi thành phố
                  String city = main.inputData();
                  list_city.add(city);
                    System.out.println("thêm thành phố thành công");
                    System.out.println("dữ liệu "+list_city.size());
                    break;
                case "2":
                    //tìm kiếm theo tên thành phố(tìm kiếm gần đúng)
                    System.out.println("danh sách thành phố tìm kiếm theo tên gần đúng");
                    String search_city = main.inputData();
                    int ket_qua = 0;
                    for (String item : list_city){
                        if (item.contains(search_city)){
                            ket_qua++;
                            System.out.println("------------------"+item+"----------------------------");
                        }
                    }
                    if (ket_qua == 0){
                        System.out.println("------------------không có tên thành phố thỏa mãn----------------------------");
                    }
                    break;
                case "3":
                    //sắp xếp tên thành pho theo alpha
                    break;
                case "4":
                   // sắp xếp tên thành pho theo alpha
                    break;
                case "5":
                    //thoát
                    exits = false;
                    break;
            }
        }while (exits);

    }

    public String menu_manage(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("1.Thêm thành phố");
        System.out.println("2.Tìm kiếm  thành phố");
        System.out.println("3 Sắp xếp thêm thành phố");
        System.out.println("4.Xóa thành phố");
        System.out.println("5.Thoát");
        System.out.println("bạn chọn chức năng nào");
        String choice = scanner.nextLine();
        return choice;
    }


    public String inputData(){
        System.out.println("mời bạn nhập vào tên thành phố");
        Scanner scanner = new Scanner(System.in);
        String city = scanner.nextLine();
       return city ;
    }


    // cho phép người dung nhập vào tên các thành phố(Không cho nhập trùng ,Không cho nhập rỗng)
    //1. tìm kiếm theo tên thành phố(tìm kiếm gần đúng)
    //2.sắp xếp tên thành pho theo alpha
    //2. xóa tên thành phố theo tên





}