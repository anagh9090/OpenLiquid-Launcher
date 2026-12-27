package Z0;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final k f4258b = new k(0);

    /* renamed from: c, reason: collision with root package name */
    public static final k f4259c = new k(1);

    /* renamed from: d, reason: collision with root package name */
    public static final k f4260d = new k(2);
    public static final k e = new k(3);

    /* renamed from: f, reason: collision with root package name */
    public static final k f4261f = new k(4);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4262a;

    public /* synthetic */ k(int i6) {
        this.f4262a = i6;
    }

    public final boolean a(int i6) {
        switch (this.f4262a) {
            case 0:
                return i6 == 2;
            case 1:
                return false;
            case 2:
                return (i6 == 3 || i6 == 5) ? false : true;
            case 3:
                return false;
            default:
                return i6 == 2;
        }
    }
}
