package h3;

import android.content.Context;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.compat.r;
import com.luutinhit.launcher6.f3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import s3.C2112a;
import s3.C2113b;
import w3.C2191m;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Launcher f21669a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f21670b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f21671c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f21672d = new ArrayList();
    public final ArrayList e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f21673f = new ArrayList();
    public final ArrayList g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f21674h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f21675i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f21676j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public C1791f f21677k;

    /* renamed from: l, reason: collision with root package name */
    public final g2.g f21678l;

    /* renamed from: m, reason: collision with root package name */
    public final g2.e f21679m;

    /* renamed from: n, reason: collision with root package name */
    public j f21680n;

    /* renamed from: o, reason: collision with root package name */
    public int f21681o;

    /* renamed from: p, reason: collision with root package name */
    public int f21682p;

    /* renamed from: q, reason: collision with root package name */
    public int f21683q;

    public l(Context context) {
        this.f21669a = (Launcher) context;
        this.f21678l = new g2.g(context, 18);
        this.f21679m = new g2.e(context, 29);
    }

    public final String a(CharSequence charSequence) {
        HashMap hashMap = this.f21676j;
        String str = (String) hashMap.get(charSequence);
        if (str == null) {
            g2.g gVar = this.f21678l;
            gVar.getClass();
            String J2 = f3.J(charSequence);
            r rVar = (r) gVar.f21504l;
            String d6 = rVar.d(rVar.c(J2));
            if (f3.J(d6).isEmpty() && J2.length() > 0) {
                int codePointAt = J2.codePointAt(0);
                d6 = Character.isDigit(codePointAt) ? "#" : Character.isLetter(codePointAt) ? (String) gVar.f21505m : "∙";
            }
            hashMap.put(charSequence, d6);
            return d6;
        }
        return str;
    }

    public final void b() {
        ArrayList arrayList = this.f21670b;
        arrayList.clear();
        arrayList.addAll(this.f21671c.values());
        g2.e eVar = this.f21679m;
        Collections.sort(arrayList, (C2112a) eVar.f21498m);
        int i6 = 0;
        if (this.f21669a.getResources().getConfiguration().locale.equals(Locale.SIMPLIFIED_CHINESE)) {
            TreeMap treeMap = new TreeMap((C2113b) eVar.f21499n);
            int size = arrayList.size();
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                C1558c c1558c = (C1558c) obj;
                String a6 = a(c1558c.f18371y);
                ArrayList arrayList2 = (ArrayList) treeMap.get(a6);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    treeMap.put(a6, arrayList2);
                }
                arrayList2.add(c1558c);
            }
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            Iterator it = treeMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList3.addAll((Collection) ((Map.Entry) it.next()).getValue());
            }
            arrayList.clear();
            arrayList.addAll(arrayList3);
        } else {
            int size2 = arrayList.size();
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                a(((C1558c) obj2).f18371y);
            }
        }
        c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00db, code lost:
    
        if (r13.equals(r9) == false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01cf  */
    /* JADX WARN: Type inference failed for: r6v16, types: [h3.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v19, types: [h3.k, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        k kVar;
        i iVar;
        int i6;
        int size;
        int i7;
        C1791f c1791f;
        int i8;
        k kVar2;
        ArrayList arrayList = this.f21672d;
        arrayList.clear();
        ArrayList arrayList2 = this.g;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        ArrayList arrayList4 = this.f21673f;
        arrayList4.clear();
        ArrayList arrayList5 = this.f21675i;
        arrayList5.clear();
        ArrayList arrayList6 = this.f21674h;
        int i9 = 1;
        if (arrayList6 != null && !arrayList6.isEmpty()) {
            int size2 = arrayList6.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj = arrayList6.get(i10);
                i10++;
                C1558c c1558c = (C1558c) this.f21671c.get((C2191m) obj);
                if (c1558c != null) {
                    arrayList5.add(c1558c);
                } else {
                    WeakReference weakReference = T1.f17362h;
                }
                if (arrayList5.size() == this.f21682p) {
                    break;
                }
            }
            if (!arrayList5.isEmpty()) {
                ?? obj2 = new Object();
                iVar = new i("");
                C1793h c1793h = new C1793h();
                c1793h.f21659b = 0;
                c1793h.f21658a = 0;
                c1793h.f21660c = obj2;
                obj2.f21667b = c1793h;
                arrayList4.add(obj2);
                arrayList2.add(iVar);
                arrayList3.add(c1793h);
                int size3 = arrayList5.size();
                i6 = 1;
                int i11 = 0;
                while (i11 < size3) {
                    Object obj3 = arrayList5.get(i11);
                    i11 += i9;
                    C1558c c1558c2 = (C1558c) obj3;
                    int i12 = i6 + 1;
                    int i13 = obj2.f21666a;
                    obj2.f21666a = i13 + 1;
                    C1793h c1793h2 = new C1793h();
                    c1793h2.f21658a = i6;
                    c1793h2.f21660c = obj2;
                    c1793h2.f21661d = "";
                    c1793h2.e = i13;
                    c1793h2.g = c1558c2;
                    c1793h2.f21659b = 2;
                    if (obj2.f21668c == null) {
                        obj2.f21668c = c1793h2;
                        iVar.f21664b = c1793h2;
                    }
                    arrayList3.add(c1793h2);
                    arrayList.add(c1558c2);
                    i6 = i12;
                    i9 = 1;
                }
                kVar = obj2;
                ArrayList arrayList7 = this.f21670b;
                size = arrayList7.size();
                String str = null;
                i7 = 0;
                k kVar3 = kVar;
                while (i7 < size) {
                    Object obj4 = arrayList7.get(i7);
                    i7++;
                    C1558c c1558c3 = (C1558c) obj4;
                    String a6 = a(c1558c3.f18371y);
                    if (kVar3 != null) {
                        kVar2 = kVar3;
                    }
                    ?? obj5 = new Object();
                    i iVar2 = new i(a6);
                    arrayList4.add(obj5);
                    arrayList2.add(iVar2);
                    C1793h c1793h3 = new C1793h();
                    c1793h3.f21659b = 0;
                    c1793h3.f21658a = i6;
                    c1793h3.f21660c = obj5;
                    obj5.f21667b = c1793h3;
                    arrayList3.add(c1793h3);
                    i6++;
                    iVar = iVar2;
                    str = a6;
                    kVar2 = obj5;
                    int i14 = i6 + 1;
                    int i15 = kVar2.f21666a;
                    ArrayList arrayList8 = arrayList7;
                    kVar2.f21666a = i15 + 1;
                    C1793h c1793h4 = new C1793h();
                    c1793h4.f21659b = 1;
                    c1793h4.f21658a = i6;
                    c1793h4.f21660c = kVar2;
                    c1793h4.f21661d = a6;
                    c1793h4.e = i15;
                    c1793h4.g = c1558c3;
                    if (kVar2.f21668c == null) {
                        kVar2.f21668c = c1793h4;
                        iVar.f21664b = c1793h4;
                    }
                    arrayList3.add(c1793h4);
                    arrayList.add(c1558c3);
                    arrayList7 = arrayList8;
                    i6 = i14;
                    kVar3 = kVar2;
                }
                if (this.f21680n != null && this.f21681o != 0) {
                    for (i8 = 0; i8 < arrayList4.size() - 1; i8++) {
                        k kVar4 = (k) arrayList4.get(i8);
                        int i16 = kVar4.f21666a;
                        int i17 = 1;
                        while (i8 < arrayList4.size() - 1) {
                            int i18 = i8 + 1;
                            if (this.f21680n.i(kVar4, (k) arrayList4.get(i18), i16, this.f21681o, i17)) {
                                k kVar5 = (k) arrayList4.remove(i18);
                                arrayList3.remove(kVar5.f21667b);
                                int indexOf = arrayList3.indexOf(kVar4.f21668c) + kVar4.f21666a;
                                for (int i19 = indexOf; i19 < kVar5.f21666a + indexOf; i19++) {
                                    C1793h c1793h5 = (C1793h) arrayList3.get(i19);
                                    c1793h5.f21660c = kVar4;
                                    c1793h5.e += kVar4.f21666a;
                                }
                                for (int indexOf2 = arrayList3.indexOf(kVar5.f21668c); indexOf2 < arrayList3.size(); indexOf2++) {
                                    ((C1793h) arrayList3.get(indexOf2)).f21658a--;
                                }
                                kVar4.f21666a += kVar5.f21666a;
                                i16 += kVar5.f21666a;
                                i17++;
                            }
                        }
                    }
                }
                if (this.f21681o != 0) {
                    int size4 = arrayList3.size();
                    int i20 = -1;
                    int i21 = 0;
                    loop7: while (true) {
                        int i22 = 0;
                        while (i21 < size4) {
                            Object obj6 = arrayList3.get(i21);
                            i21++;
                            C1793h c1793h6 = (C1793h) obj6;
                            c1793h6.f21662f = 0;
                            int i23 = c1793h6.f21659b;
                            if (i23 == 0) {
                                break;
                            }
                            if (i23 == 1 || i23 == 2) {
                                if (i22 % this.f21681o == 0) {
                                    i20++;
                                }
                                c1793h6.f21662f = i20;
                                i22++;
                            }
                        }
                    }
                    this.f21683q = i20 + 1;
                    float size5 = 1.0f / arrayList2.size();
                    int size6 = arrayList2.size();
                    float f6 = 0.0f;
                    int i24 = 0;
                    while (i24 < size6) {
                        Object obj7 = arrayList2.get(i24);
                        i24++;
                        i iVar3 = (i) obj7;
                        int i25 = iVar3.f21664b.f21659b;
                        if (i25 != 1 && i25 != 2) {
                            iVar3.f21665c = 0.0f;
                        } else {
                            iVar3.f21665c = f6;
                            f6 += size5;
                        }
                    }
                }
                c1791f = this.f21677k;
                if (c1791f == null) {
                    c1791f.f();
                    return;
                }
                return;
            }
        }
        kVar = null;
        iVar = null;
        i6 = 0;
        ArrayList arrayList72 = this.f21670b;
        size = arrayList72.size();
        String str2 = null;
        i7 = 0;
        k kVar32 = kVar;
        while (i7 < size) {
        }
        if (this.f21680n != null) {
            while (i8 < arrayList4.size() - 1) {
            }
        }
        if (this.f21681o != 0) {
        }
        c1791f = this.f21677k;
        if (c1791f == null) {
        }
    }
}
