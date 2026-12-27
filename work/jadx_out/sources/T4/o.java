package T4;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3443a;

    public o(int i6) {
        switch (i6) {
            case 1:
                this.f3443a = new ArrayList();
                return;
            case 2:
                this.f3443a = new ArrayList();
                return;
            default:
                this.f3443a = new ArrayList(20);
                return;
        }
    }

    public void a(String str, String str2) {
        ArrayList arrayList = this.f3443a;
        arrayList.add(str);
        arrayList.add(str2.trim());
    }

    public synchronized X0.l b(Class cls) {
        int size = this.f3443a.size();
        for (int i6 = 0; i6 < size; i6++) {
            n1.d dVar = (n1.d) this.f3443a.get(i6);
            if (dVar.f23124a.isAssignableFrom(cls)) {
                return dVar.f23125b;
            }
        }
        return null;
    }

    public synchronized l1.a c(Class cls, Class cls2) {
        boolean z5;
        if (cls2.isAssignableFrom(cls)) {
            return l1.c.f22271l;
        }
        ArrayList arrayList = this.f3443a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            l1.b bVar = (l1.b) obj;
            if (bVar.f22268a.isAssignableFrom(cls) && cls2.isAssignableFrom(bVar.f22269b)) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                return bVar.f22270c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized ArrayList d(Class cls, Class cls2) {
        boolean z5;
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        ArrayList arrayList2 = this.f3443a;
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            l1.b bVar = (l1.b) obj;
            if (bVar.f22268a.isAssignableFrom(cls) && cls2.isAssignableFrom(bVar.f22269b)) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && !arrayList.contains(bVar.f22269b)) {
                arrayList.add(bVar.f22269b);
            }
        }
        return arrayList;
    }

    public void e(String str) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f3443a;
            if (i6 < arrayList.size()) {
                if (str.equalsIgnoreCase((String) arrayList.get(i6))) {
                    arrayList.remove(i6);
                    arrayList.remove(i6);
                    i6 -= 2;
                }
                i6 += 2;
            } else {
                return;
            }
        }
    }

    public void f(String str, String str2) {
        p.a(str);
        p.b(str2, str);
        e(str);
        a(str, str2);
    }
}
