package D3;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f922k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f923l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f924m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f925n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f926o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f927p;

    public /* synthetic */ l(s sVar, int i6, List list, String str, String str2) {
        this.f922k = 0;
        this.f926o = sVar;
        this.f923l = i6;
        this.f927p = list;
        this.f924m = str;
        this.f925n = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f922k) {
            case 0:
                s sVar = (s) this.f926o;
                if (this.f923l == sVar.f985b0 && !sVar.f967G) {
                    ValueAnimator valueAnimator = sVar.f966F;
                    List list = (List) this.f927p;
                    String str = this.f924m;
                    String str2 = (String) this.f925n;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        sVar.f987d0 = list;
                        sVar.f988e0 = str;
                        sVar.f0 = str2;
                        return;
                    }
                    sVar.c(str, str2, list);
                    return;
                }
                return;
            case 1:
                O3.b bVar = (O3.b) this.f926o;
                boolean z5 = bVar.f2328w;
                Handler handler = bVar.f2322q;
                String str3 = this.f924m;
                if (!z5) {
                    int i6 = bVar.f2326u;
                    int i7 = this.f923l;
                    if (i7 == i6) {
                        handler.post(new l(bVar, str3, i7, c2.a.L(bVar.f2319n, (String) this.f925n, 128, 128, Bitmap.Config.RGB_565), (O3.a) this.f927p, 2));
                        return;
                    }
                }
                handler.post(new B3.t(2, bVar, str3));
                return;
            case 2:
                O3.b bVar2 = (O3.b) this.f926o;
                HashSet hashSet = bVar2.f2325t;
                String str4 = this.f924m;
                hashSet.remove(str4);
                boolean z6 = bVar2.f2328w;
                Bitmap bitmap = (Bitmap) this.f927p;
                if (!z6) {
                    if (this.f923l == bVar2.f2326u) {
                        if (bitmap != null && !bitmap.isRecycled()) {
                            bVar2.f2324s.put(str4, bitmap);
                            O3.a aVar = (O3.a) this.f925n;
                            if (TextUtils.equals(aVar.f2313H, str4)) {
                                aVar.f2311F.setImageBitmap(bitmap);
                                return;
                            }
                            int i8 = 0;
                            while (true) {
                                ArrayList arrayList = bVar2.f2320o;
                                if (i8 < arrayList.size()) {
                                    if (TextUtils.equals(((P3.l) arrayList.get(i8)).f2536a, str4)) {
                                        bVar2.f23586k.d(i8, 1, O3.b.f2315E);
                                        return;
                                    }
                                    i8++;
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                    return;
                }
                return;
            default:
                O3.e eVar = (O3.e) this.f926o;
                HashSet hashSet2 = eVar.f2359u;
                String str5 = this.f924m;
                hashSet2.remove(str5);
                boolean z7 = eVar.f2351G;
                Bitmap bitmap2 = (Bitmap) this.f927p;
                if (!z7) {
                    if (this.f923l == eVar.f2360v) {
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            eVar.f2358t.put(str5, bitmap2);
                            O3.d dVar = (O3.d) this.f925n;
                            if (TextUtils.equals(dVar.f2343J, str5)) {
                                dVar.f2339F.setImageBitmap(bitmap2);
                                return;
                            }
                            int i9 = 0;
                            while (true) {
                                ArrayList arrayList2 = eVar.f2353o;
                                if (i9 < arrayList2.size()) {
                                    if (TextUtils.equals(((P3.l) arrayList2.get(i9)).f2536a, str5)) {
                                        eVar.f23586k.d(i9, 1, O3.e.f2344H);
                                        return;
                                    }
                                    i9++;
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                }
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ l(O3.b bVar, int i6, String str, String str2, O3.a aVar) {
        this.f922k = 1;
        this.f926o = bVar;
        this.f923l = i6;
        this.f924m = str;
        this.f925n = str2;
        this.f927p = aVar;
    }

    public /* synthetic */ l(AbstractC2049D abstractC2049D, String str, int i6, Bitmap bitmap, e0 e0Var, int i7) {
        this.f922k = i7;
        this.f926o = abstractC2049D;
        this.f924m = str;
        this.f923l = i6;
        this.f927p = bitmap;
        this.f925n = e0Var;
    }
}
