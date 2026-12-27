package H;

import B3.t;
import G0.n;
import L.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import com.luutinhit.launcher6.s3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import r.C2044j;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final com.bumptech.glide.e f1418a;

    /* renamed from: b, reason: collision with root package name */
    public static final s3 f1419b;

    static {
        android.support.v4.media.session.i.a("TypefaceCompat static init");
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            f1418a = new com.bumptech.glide.e();
        } else if (i6 >= 28) {
            f1418a = new h();
        } else if (i6 >= 26) {
            f1418a = new h();
        } else if (i6 >= 24 && g.g != null) {
            f1418a = new com.bumptech.glide.e();
        } else {
            f1418a = new com.bumptech.glide.e();
        }
        f1419b = new s3(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        if (r8.equals(r11) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, G.e eVar, Resources resources, int i6, String str, int i7, int i8, G.b bVar, boolean z5) {
        Typeface t5;
        Typeface typeface;
        boolean z6;
        int i9;
        List unmodifiableList;
        Handler handler;
        int i10 = 9;
        int i11 = 0;
        int i12 = 1;
        int i13 = -3;
        if (eVar instanceof G.h) {
            G.h hVar = (G.h) eVar;
            String str2 = hVar.e;
            t5 = null;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new t(i12, bVar, typeface));
                }
                return typeface;
            }
            if (!z5 ? bVar == null : hVar.f1230d == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z5) {
                i9 = hVar.f1229c;
            } else {
                i9 = -1;
            }
            Handler handler2 = new Handler(Looper.getMainLooper());
            R0.f fVar = new R0.f();
            fVar.f2873l = bVar;
            L.d dVar = hVar.f1228b;
            if (dVar != null) {
                Object[] objArr = {hVar.f1227a, dVar};
                ArrayList arrayList = new ArrayList(2);
                int i14 = 0;
                for (int i15 = 2; i14 < i15; i15 = 2) {
                    Object obj = objArr[i14];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                    i14++;
                }
                unmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {hVar.f1227a};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = Collections.unmodifiableList(arrayList2);
            }
            l lVar = new l(handler2);
            g2.g gVar = new g2.g(3, fVar, lVar);
            if (z6) {
                if (unmodifiableList.size() <= 1) {
                    L.d dVar2 = (L.d) unmodifiableList.get(0);
                    s3 s3Var = L.h.f2031a;
                    ArrayList arrayList3 = new ArrayList(1);
                    Object obj3 = new Object[]{dVar2}[0];
                    Objects.requireNonNull(obj3);
                    arrayList3.add(obj3);
                    String a6 = L.h.a(i8, Collections.unmodifiableList(arrayList3));
                    Typeface typeface2 = (Typeface) L.h.f2031a.h(a6);
                    if (typeface2 != null) {
                        lVar.execute(new A1.d(i10, fVar, typeface2));
                        t5 = typeface2;
                    } else if (i9 == -1) {
                        Object[] objArr3 = {dVar2};
                        ArrayList arrayList4 = new ArrayList(1);
                        Object obj4 = objArr3[0];
                        Objects.requireNonNull(obj4);
                        arrayList4.add(obj4);
                        L.g b2 = L.h.b(a6, context, Collections.unmodifiableList(arrayList4), i8);
                        gVar.P(b2);
                        t5 = b2.f2029a;
                    } else {
                        try {
                            try {
                                try {
                                    L.g gVar2 = (L.g) L.h.f2032b.submit(new L.e(a6, context, dVar2, i8, 0)).get(i9, TimeUnit.MILLISECONDS);
                                    gVar.P(gVar2);
                                    t5 = gVar2.f2029a;
                                } catch (InterruptedException e) {
                                    throw e;
                                }
                            } catch (ExecutionException e4) {
                                throw new RuntimeException(e4);
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException unused2) {
                            ((l) gVar.f21505m).execute(new n(i13, i12, (R0.f) gVar.f21504l));
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
            } else {
                String a7 = L.h.a(i8, unmodifiableList);
                Typeface typeface3 = (Typeface) L.h.f2031a.h(a7);
                if (typeface3 != null) {
                    lVar.execute(new A1.d(i10, fVar, typeface3));
                    t5 = typeface3;
                } else {
                    L.f fVar2 = new L.f(i11, gVar);
                    synchronized (L.h.f2033c) {
                        try {
                            C2044j c2044j = L.h.f2034d;
                            ArrayList arrayList5 = (ArrayList) c2044j.get(a7);
                            if (arrayList5 != null) {
                                arrayList5.add(fVar2);
                            } else {
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(fVar2);
                                c2044j.put(a7, arrayList6);
                                L.e eVar2 = new L.e(a7, context, unmodifiableList, i8, 1);
                                ThreadPoolExecutor threadPoolExecutor = L.h.f2032b;
                                L.f fVar3 = new L.f(i12, a7);
                                if (Looper.myLooper() == null) {
                                    handler = new Handler(Looper.getMainLooper());
                                } else {
                                    handler = new Handler();
                                }
                                B3.g gVar3 = new B3.g(7);
                                gVar3.f558l = eVar2;
                                gVar3.f559m = fVar3;
                                gVar3.f560n = handler;
                                threadPoolExecutor.execute(gVar3);
                            }
                        } finally {
                        }
                    }
                }
            }
        } else {
            t5 = f1418a.t(context, (G.f) eVar, resources, i8);
            if (bVar != null) {
                if (t5 != null) {
                    new Handler(Looper.getMainLooper()).post(new t(i12, bVar, t5));
                } else {
                    bVar.a(-3);
                }
            }
        }
        if (t5 != null) {
            f1419b.p(b(resources, i6, str, i7, i8), t5);
        }
        return t5;
    }

    public static String b(Resources resources, int i6, String str, int i7, int i8) {
        return resources.getResourcePackageName(i6) + '-' + str + '-' + i7 + '-' + i6 + '-' + i8;
    }
}
