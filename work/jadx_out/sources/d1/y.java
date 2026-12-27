package d1;

import java.util.ArrayList;
import java.util.HashSet;
import t1.C2123b;

/* loaded from: classes.dex */
public final class y {
    public static final C1702B e = new C1702B(10);

    /* renamed from: f, reason: collision with root package name */
    public static final C1703C f21100f = new C1703C(2);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21101a;

    /* renamed from: b, reason: collision with root package name */
    public final C1702B f21102b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f21103c;

    /* renamed from: d, reason: collision with root package name */
    public final C2123b f21104d;

    public y(C2123b c2123b) {
        C1702B c1702b = e;
        this.f21101a = new ArrayList();
        this.f21103c = new HashSet();
        this.f21104d = c2123b;
        this.f21102b = c1702b;
    }

    public final synchronized void a(Class cls, Class cls2, t tVar) {
        x xVar = new x(cls, cls2, tVar);
        ArrayList arrayList = this.f21101a;
        arrayList.add(arrayList.size(), xVar);
    }

    public final synchronized s b(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.f21101a;
            int size = arrayList2.size();
            boolean z5 = false;
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                x xVar = (x) obj;
                if (this.f21103c.contains(xVar)) {
                    z5 = true;
                } else if (xVar.f21097a.isAssignableFrom(cls) && xVar.f21098b.isAssignableFrom(cls2)) {
                    this.f21103c.add(xVar);
                    arrayList.add(xVar.f21099c.w(this));
                    this.f21103c.remove(xVar);
                }
            }
            if (arrayList.size() > 1) {
                C1702B c1702b = this.f21102b;
                C2123b c2123b = this.f21104d;
                c1702b.getClass();
                return new C1709c(2, arrayList, c2123b);
            }
            if (arrayList.size() == 1) {
                return (s) arrayList.get(0);
            }
            if (z5) {
                return f21100f;
            }
            throw new RuntimeException("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            this.f21103c.clear();
            throw th;
        }
    }

    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = this.f21101a;
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                x xVar = (x) obj;
                if (!this.f21103c.contains(xVar) && xVar.f21097a.isAssignableFrom(cls)) {
                    this.f21103c.add(xVar);
                    arrayList.add(xVar.f21099c.w(this));
                    this.f21103c.remove(xVar);
                }
            }
        } catch (Throwable th) {
            this.f21103c.clear();
            throw th;
        }
        return arrayList;
    }

    public final synchronized ArrayList d(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.f21101a;
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            x xVar = (x) obj;
            if (!arrayList.contains(xVar.f21098b) && xVar.f21097a.isAssignableFrom(cls)) {
                arrayList.add(xVar.f21098b);
            }
        }
        return arrayList;
    }
}
