package P4;

/* renamed from: P4.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0113v {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2655a = 0;

    static {
        String str;
        boolean z5;
        int i6 = R4.r.f3002a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        boolean z6 = false;
        if (str != null) {
            z5 = Boolean.parseBoolean(str);
        } else {
            z5 = false;
        }
        if (!z5) {
            RunnableC0112u runnableC0112u = RunnableC0112u.f2653s;
            return;
        }
        S4.d dVar = AbstractC0117z.f2657a;
        Q4.c cVar = R4.m.f3000a;
        Q4.c cVar2 = cVar.f2827o;
        if (cVar != null) {
            z6 = true;
        }
        if (!z6) {
            RunnableC0112u runnableC0112u2 = RunnableC0112u.f2653s;
        }
    }
}
