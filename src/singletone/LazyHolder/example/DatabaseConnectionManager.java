package singletone.LazyHolder.example;

public class DatabaseConnectionManager {

    // 1. 외부에서 new 생성 불가
    private DatabaseConnectionManager(){
        System.out.println("Database Connection Manager");
    }

    // 2. Holder
    private static class Holder {
        private static final DatabaseConnectionManager INSTANCE = new DatabaseConnectionManager();
    }

    // 3. 인스턴스 접근 메서드
    public static DatabaseConnectionManager getInstance(){
        return Holder.INSTANCE;
    }

    public void connect(){
        System.out.println("DB 연결 중");
    }

    public void disconnect(){
        System.out.println("DB 종료");
    }
}
