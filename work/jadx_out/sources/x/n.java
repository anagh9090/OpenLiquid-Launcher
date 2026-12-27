package x;

import com.google.android.gms.internal.ads.Up;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: f, reason: collision with root package name */
    public static int f24981f;

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f24982a;

    /* renamed from: b, reason: collision with root package name */
    public int f24983b;

    /* renamed from: c, reason: collision with root package name */
    public int f24984c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f24985d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.f24982a.size();
        if (this.e != -1 && size > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                n nVar = (n) arrayList.get(i6);
                if (this.e == nVar.f24983b) {
                    c(this.f24984c, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(u.c cVar, int i6) {
        int n2;
        int n5;
        ArrayList arrayList = this.f24982a;
        if (arrayList.size() == 0) {
            return 0;
        }
        w.f fVar = (w.f) ((w.e) arrayList.get(0)).f24452U;
        cVar.t();
        fVar.b(cVar, false);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((w.e) arrayList.get(i7)).b(cVar, false);
        }
        if (i6 == 0 && fVar.f24502C0 > 0) {
            w.j.a(fVar, cVar, arrayList, 0);
        }
        if (i6 == 1 && fVar.f24503D0 > 0) {
            w.j.a(fVar, cVar, arrayList, 1);
        }
        try {
            cVar.p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f24985d = new ArrayList();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            w.e eVar = (w.e) arrayList.get(i8);
            com.bumptech.glide.manager.d dVar = new com.bumptech.glide.manager.d(23);
            new WeakReference(eVar);
            u.c.n(eVar.f24440I);
            u.c.n(eVar.f24441J);
            u.c.n(eVar.f24442K);
            u.c.n(eVar.f24443L);
            u.c.n(eVar.f24444M);
            this.f24985d.add(dVar);
        }
        if (i6 == 0) {
            n2 = u.c.n(fVar.f24440I);
            n5 = u.c.n(fVar.f24442K);
            cVar.t();
        } else {
            n2 = u.c.n(fVar.f24441J);
            n5 = u.c.n(fVar.f24443L);
            cVar.t();
        }
        return n5 - n2;
    }

    public final void c(int i6, n nVar) {
        ArrayList arrayList = this.f24982a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            w.e eVar = (w.e) obj;
            ArrayList arrayList2 = nVar.f24982a;
            if (!arrayList2.contains(eVar)) {
                arrayList2.add(eVar);
            }
            int i8 = nVar.f24983b;
            if (i6 == 0) {
                eVar.f24490r0 = i8;
            } else {
                eVar.f24492s0 = i8;
            }
        }
        this.e = nVar.f24983b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i6 = this.f24984c;
        if (i6 == 0) {
            str = "Horizontal";
        } else if (i6 == 1) {
            str = "Vertical";
        } else if (i6 == 2) {
            str = "Both";
        } else {
            str = "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String p5 = Up.p(sb, this.f24983b, "] <");
        ArrayList arrayList = this.f24982a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            p5 = p5 + " " + ((w.e) obj).f24474j0;
        }
        return Up.n(p5, " >");
    }
}
