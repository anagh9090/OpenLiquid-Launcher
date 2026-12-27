package m;

/* renamed from: m.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1938s0 {

    /* renamed from: a, reason: collision with root package name */
    public int f22620a;

    /* renamed from: b, reason: collision with root package name */
    public int f22621b;

    /* renamed from: c, reason: collision with root package name */
    public int f22622c;

    /* renamed from: d, reason: collision with root package name */
    public int f22623d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f22624f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f22625h;

    public final void a(int i6, int i7) {
        this.f22622c = i6;
        this.f22623d = i7;
        this.f22625h = true;
        if (this.g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f22620a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f22621b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f22620a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f22621b = i7;
        }
    }
}
