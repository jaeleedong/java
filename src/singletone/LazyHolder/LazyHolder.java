package singletone.LazyHolder;

public class LazyHolder {

    private LazyHolder() {}

    private static class Holder{
        private static final LazyHolder INSTANCE = new LazyHolder();
    }

    public static LazyHolder getInstance(){
        return Holder.INSTANCE;
    }
}

/*
main()
 └── Singleton.getInstance()
        └── 최초 호출 시점에만 Holder 클래스 로딩
               └── INSTANCE 생성 (딱 한 번)
 */
