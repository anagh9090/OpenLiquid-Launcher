package com.google.android.gms.ads.internal.util;

import O.S;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.AbstractC1024o1;
import com.google.android.gms.internal.ads.Up;
import d1.C1708b;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import r0.AbstractC2049D;
import r0.InterfaceC2059N;
import r0.e0;
import s0.C2100b;
import t0.AbstractC2121a;
import x0.C2223c;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7055a;

    /* renamed from: b, reason: collision with root package name */
    public int f7056b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7057c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7058d;
    public Serializable e;

    /* renamed from: f, reason: collision with root package name */
    public Object f7059f;

    public /* synthetic */ p() {
        this.f7055a = 3;
    }

    public static void d(String str) {
        int i6;
        boolean z5;
        if (!str.equalsIgnoreCase(":memory:")) {
            int length = str.length() - 1;
            int i7 = 0;
            boolean z6 = false;
            while (i7 <= length) {
                if (!z6) {
                    i6 = i7;
                } else {
                    i6 = length;
                }
                char charAt = str.charAt(i6);
                if (charAt < ' ' || charAt == ' ') {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z6) {
                    if (!z5) {
                        z6 = true;
                    } else {
                        i7++;
                    }
                } else if (!z5) {
                    break;
                } else {
                    length--;
                }
            }
            if (str.subSequence(i7, length + 1).toString().length() != 0) {
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [double[], java.io.Serializable] */
    public void a(double d6, float f6) {
        int length = ((float[]) this.f7057c).length + 1;
        int binarySearch = Arrays.binarySearch((double[]) this.f7058d, d6);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f7058d = Arrays.copyOf((double[]) this.f7058d, length);
        this.f7057c = Arrays.copyOf((float[]) this.f7057c, length);
        this.e = new double[length];
        double[] dArr = (double[]) this.f7058d;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        ((double[]) this.f7058d)[binarySearch] = d6;
        ((float[]) this.f7057c)[binarySearch] = f6;
    }

    public void b(int i6, View view, boolean z5) {
        int h6;
        RecyclerView recyclerView = (RecyclerView) ((androidx.media.j) this.f7057c).f6352l;
        if (i6 < 0) {
            h6 = recyclerView.getChildCount();
        } else {
            h6 = h(i6);
        }
        ((A1.e) this.f7058d).n(h6, z5);
        if (z5) {
            m(view);
        }
        recyclerView.addView(view, h6);
        e0 S5 = RecyclerView.S(view);
        AbstractC2049D abstractC2049D = recyclerView.f6467w;
        if (abstractC2049D != null && S5 != null) {
            abstractC2049D.o(S5);
        }
        ArrayList arrayList = recyclerView.f6423M;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((InterfaceC2059N) recyclerView.f6423M.get(size)).a(view);
            }
        }
    }

    public void c(View view, int i6, ViewGroup.LayoutParams layoutParams, boolean z5) {
        int h6;
        RecyclerView recyclerView = (RecyclerView) ((androidx.media.j) this.f7057c).f6352l;
        if (i6 < 0) {
            h6 = recyclerView.getChildCount();
        } else {
            h6 = h(i6);
        }
        ((A1.e) this.f7058d).n(h6, z5);
        if (z5) {
            m(view);
        }
        e0 S5 = RecyclerView.S(view);
        if (S5 != null) {
            if (!S5.y() && !S5.D()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(S5);
                throw new IllegalArgumentException(Up.l(recyclerView, sb));
            }
            if (RecyclerView.f6392L0) {
                S5.toString();
            }
            S5.f23690t &= -257;
        } else if (RecyclerView.f6391K0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(h6);
            throw new IllegalArgumentException(Up.l(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, h6, layoutParams);
    }

    public void e(int i6) {
        int h6 = h(i6);
        ((A1.e) this.f7058d).o(h6);
        RecyclerView recyclerView = (RecyclerView) ((androidx.media.j) this.f7057c).f6352l;
        View childAt = recyclerView.getChildAt(h6);
        if (childAt != null) {
            e0 S5 = RecyclerView.S(childAt);
            if (S5 != null) {
                if (S5.y() && !S5.D()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(S5);
                    throw new IllegalArgumentException(Up.l(recyclerView, sb));
                }
                if (RecyclerView.f6392L0) {
                    S5.toString();
                }
                S5.e(256);
            }
        } else if (RecyclerView.f6391K0) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(h6);
            throw new IllegalArgumentException(Up.l(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(h6);
    }

    public View f(int i6) {
        return ((RecyclerView) ((androidx.media.j) this.f7057c).f6352l).getChildAt(h(i6));
    }

    public int g() {
        return ((RecyclerView) ((androidx.media.j) this.f7057c).f6352l).getChildCount() - ((ArrayList) this.e).size();
    }

    public int h(int i6) {
        if (i6 < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((androidx.media.j) this.f7057c).f6352l).getChildCount();
        int i7 = i6;
        while (i7 < childCount) {
            A1.e eVar = (A1.e) this.f7058d;
            int h6 = i6 - (i7 - eVar.h(i7));
            if (h6 == 0) {
                while (eVar.m(i7)) {
                    i7++;
                }
                return i7;
            }
            i7 += h6;
        }
        return -1;
    }

    public double i(double d6) {
        if (d6 <= 0.0d) {
            return 0.0d;
        }
        if (d6 >= 1.0d) {
            return 1.0d;
        }
        int binarySearch = Arrays.binarySearch((double[]) this.f7058d, d6);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        float[] fArr = (float[]) this.f7057c;
        float f6 = fArr[binarySearch];
        int i6 = binarySearch - 1;
        float f7 = fArr[i6];
        double d7 = f6 - f7;
        double[] dArr = (double[]) this.f7058d;
        double d8 = dArr[binarySearch];
        double d9 = dArr[i6];
        double d10 = d7 / (d8 - d9);
        return ((((d6 * d6) - (d9 * d9)) * d10) / 2.0d) + ((d6 - d9) * (f7 - (d10 * d9))) + ((double[]) this.e)[i6];
    }

    public View j(int i6) {
        return ((RecyclerView) ((androidx.media.j) this.f7057c).f6352l).getChildAt(i6);
    }

    public int k() {
        return ((RecyclerView) ((androidx.media.j) this.f7057c).f6352l).getChildCount();
    }

    public double l(double d6, double d7) {
        double abs;
        double i6 = i(d6) + d7;
        switch (this.f7056b) {
            case 1:
                return Math.signum(0.5d - (i6 % 1.0d));
            case 2:
                abs = Math.abs((((i6 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((i6 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((i6 * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos((d7 + i6) * 6.283185307179586d);
            case 6:
                double abs2 = 1.0d - Math.abs(((i6 * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            case 7:
                return ((v.i) this.f7059f).w(i6 % 1.0d);
            default:
                return Math.sin(6.283185307179586d * i6);
        }
        return 1.0d - abs;
    }

    public void m(View view) {
        ((ArrayList) this.e).add(view);
        androidx.media.j jVar = (androidx.media.j) this.f7057c;
        e0 S5 = RecyclerView.S(view);
        if (S5 != null) {
            int i6 = S5.f23678A;
            View view2 = S5.f23681k;
            if (i6 != -1) {
                S5.f23696z = i6;
            } else {
                WeakHashMap weakHashMap = S.f2213a;
                S5.f23696z = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = (RecyclerView) jVar.f6352l;
            if (recyclerView.X()) {
                S5.f23678A = 4;
                recyclerView.f6410E0.add(S5);
            } else {
                WeakHashMap weakHashMap2 = S.f2213a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public void o(C2223c c2223c) {
        Cursor A5 = c2223c.A("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z5 = false;
            if (A5.moveToFirst()) {
                if (A5.getInt(0) == 0) {
                    z5 = true;
                }
            }
            A5.close();
            AbstractC1024o1 abstractC1024o1 = (AbstractC1024o1) this.f7058d;
            abstractC1024o1.a(c2223c);
            if (!z5) {
                W1.H f6 = abstractC1024o1.f(c2223c);
                if (!f6.f3837a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + f6.f3838b);
                }
            }
            s(c2223c);
            abstractC1024o1.c(c2223c);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                e2.e.f(A5, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p(C2223c c2223c) {
        boolean z5;
        String str;
        Cursor A5 = c2223c.A("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            if (A5.moveToFirst()) {
                if (A5.getInt(0) != 0) {
                    z5 = true;
                    A5.close();
                    AbstractC1024o1 abstractC1024o1 = (AbstractC1024o1) this.f7058d;
                    if (!z5) {
                        Cursor B5 = c2223c.B(new E1.g("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                        try {
                            if (B5.moveToFirst()) {
                                str = B5.getString(0);
                            } else {
                                str = null;
                            }
                            B5.close();
                            String str2 = (String) this.e;
                            if (!str2.equals(str) && !((String) this.f7059f).equals(str)) {
                                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + str2 + ", found: " + str);
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                e2.e.f(B5, th);
                                throw th2;
                            }
                        }
                    } else {
                        W1.H f6 = abstractC1024o1.f(c2223c);
                        if (f6.f3837a) {
                            s(c2223c);
                        } else {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + f6.f3838b);
                        }
                    }
                    abstractC1024o1.d(c2223c);
                    this.f7057c = null;
                }
            }
            z5 = false;
            A5.close();
            AbstractC1024o1 abstractC1024o12 = (AbstractC1024o1) this.f7058d;
            if (!z5) {
            }
            abstractC1024o12.d(c2223c);
            this.f7057c = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                e2.e.f(A5, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0085 A[EDGE_INSN: B:61:0x0085->B:44:0x0085 BREAK  A[LOOP:1: B:23:0x0022->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(C2223c c2223c, int i6, int i7) {
        LinkedHashSet linkedHashSet;
        boolean z5;
        boolean z6;
        Iterable iterable;
        TreeMap treeMap;
        Set<Integer> keySet;
        boolean z7;
        C2100b c2100b = (C2100b) this.f7057c;
        AbstractC1024o1 abstractC1024o1 = (AbstractC1024o1) this.f7058d;
        if (c2100b != null) {
            C1708b c1708b = c2100b.f23915d;
            c1708b.getClass();
            if (i6 == i7) {
                iterable = w4.p.f24945k;
            } else {
                if (i7 > i6) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                ArrayList arrayList = new ArrayList();
                int i8 = i6;
                do {
                    if (z6) {
                        if (i8 >= i7) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) ((LinkedHashMap) c1708b.f21053l).get(Integer.valueOf(i8));
                        if (treeMap == null) {
                            break;
                        }
                        if (z6) {
                            keySet = treeMap.descendingKeySet();
                        } else {
                            keySet = treeMap.keySet();
                        }
                        for (Integer num : keySet) {
                            if (z6) {
                                int i9 = i8 + 1;
                                I4.d.d(num, "targetVersion");
                                int intValue = num.intValue();
                                if (i9 <= intValue && intValue <= i7) {
                                    Object obj = treeMap.get(num);
                                    I4.d.b(obj);
                                    arrayList.add(obj);
                                    i8 = num.intValue();
                                    z7 = true;
                                    break;
                                }
                            } else {
                                I4.d.d(num, "targetVersion");
                                int intValue2 = num.intValue();
                                if (i7 <= intValue2 && intValue2 < i8) {
                                    Object obj2 = treeMap.get(num);
                                    I4.d.b(obj2);
                                    arrayList.add(obj2);
                                    i8 = num.intValue();
                                    z7 = true;
                                    break;
                                    break;
                                }
                            }
                        }
                        z7 = false;
                    } else {
                        if (i8 <= i7) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) ((LinkedHashMap) c1708b.f21053l).get(Integer.valueOf(i8));
                        if (treeMap == null) {
                        }
                    }
                } while (z7);
                iterable = null;
            }
            if (iterable != null) {
                abstractC1024o1.e(c2223c);
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((AbstractC2121a) it.next()).a(c2223c);
                }
                W1.H f6 = abstractC1024o1.f(c2223c);
                if (f6.f3837a) {
                    s(c2223c);
                    return;
                }
                throw new IllegalStateException("Migration didn't properly handle: " + f6.f3838b);
            }
        }
        C2100b c2100b2 = (C2100b) this.f7057c;
        if (c2100b2 != null) {
            if ((i6 <= i7 || !c2100b2.f23920k) && c2100b2.f23919j && ((linkedHashSet = c2100b2.f23921l) == null || !linkedHashSet.contains(Integer.valueOf(i6)))) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                abstractC1024o1.b(c2223c);
                abstractC1024o1.a(c2223c);
                return;
            }
        }
        throw new IllegalStateException("A migration from " + i6 + " to " + i7 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    public void r(View view) {
        if (((ArrayList) this.e).remove(view)) {
            androidx.media.j jVar = (androidx.media.j) this.f7057c;
            e0 S5 = RecyclerView.S(view);
            if (S5 != null) {
                int i6 = S5.f23696z;
                RecyclerView recyclerView = (RecyclerView) jVar.f6352l;
                if (recyclerView.X()) {
                    S5.f23678A = i6;
                    recyclerView.f6410E0.add(S5);
                } else {
                    WeakHashMap weakHashMap = S.f2213a;
                    S5.f23681k.setImportantForAccessibility(i6);
                }
                S5.f23696z = 0;
            }
        }
    }

    public void s(C2223c c2223c) {
        c2223c.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        c2223c.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) this.e) + "')");
    }

    public String toString() {
        switch (this.f7055a) {
            case 1:
                return ((A1.e) this.f7058d).toString() + ", hidden list:" + ((ArrayList) this.e).size();
            case 2:
            default:
                return super.toString();
            case 3:
                return "pos =" + Arrays.toString((double[]) this.f7058d) + " period=" + Arrays.toString((float[]) this.f7057c);
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [double[], java.io.Serializable] */
    public p(g2.e eVar) {
        this.f7055a = 0;
        ArrayList arrayList = (ArrayList) eVar.f21498m;
        int size = arrayList.size();
        this.f7057c = (String[]) ((ArrayList) eVar.f21497l).toArray(new String[size]);
        int size2 = arrayList.size();
        double[] dArr = new double[size2];
        for (int i6 = 0; i6 < size2; i6++) {
            dArr[i6] = ((Double) arrayList.get(i6)).doubleValue();
        }
        this.f7058d = dArr;
        ArrayList arrayList2 = (ArrayList) eVar.f21499n;
        int size3 = arrayList2.size();
        ?? r22 = new double[size3];
        for (int i7 = 0; i7 < size3; i7++) {
            r22[i7] = ((Double) arrayList2.get(i7)).doubleValue();
        }
        this.e = r22;
        this.f7059f = new int[size];
        this.f7056b = 0;
    }

    public p(C2100b c2100b, AbstractC1024o1 abstractC1024o1, String str, String str2) {
        this.f7055a = 2;
        int i6 = abstractC1024o1.f13330b;
        this.f7055a = 2;
        this.f7056b = i6;
        this.f7057c = c2100b;
        this.f7058d = abstractC1024o1;
        this.e = str;
        this.f7059f = str2;
    }

    public p(androidx.media.j jVar) {
        this.f7055a = 1;
        this.f7056b = 0;
        this.f7057c = jVar;
        this.f7058d = new A1.e(8);
        this.e = new ArrayList();
    }

    public void n(C2223c c2223c) {
    }
}
