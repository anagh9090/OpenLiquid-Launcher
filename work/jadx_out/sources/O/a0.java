package O;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class a0 extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public static Field f2233c = null;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f2234d = false;
    public static Constructor e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f2235f = false;

    /* renamed from: a, reason: collision with root package name */
    public WindowInsets f2236a;

    /* renamed from: b, reason: collision with root package name */
    public H.b f2237b;

    public a0() {
        this.f2236a = e();
    }

    private static WindowInsets e() {
        if (!f2234d) {
            try {
                f2233c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f2234d = true;
        }
        Field field = f2233c;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!f2235f) {
            try {
                e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            f2235f = true;
        }
        Constructor constructor = e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // O.e0
    public p0 b() {
        a();
        p0 h6 = p0.h(this.f2236a, null);
        l0 l0Var = h6.f2283a;
        l0Var.o(null);
        l0Var.q(this.f2237b);
        return h6;
    }

    @Override // O.e0
    public void c(H.b bVar) {
        this.f2237b = bVar;
    }

    @Override // O.e0
    public void d(H.b bVar) {
        WindowInsets windowInsets = this.f2236a;
        if (windowInsets != null) {
            this.f2236a = windowInsets.replaceSystemWindowInsets(bVar.f1411a, bVar.f1412b, bVar.f1413c, bVar.f1414d);
        }
    }

    public a0(p0 p0Var) {
        super(p0Var);
        this.f2236a = p0Var.g();
    }
}
