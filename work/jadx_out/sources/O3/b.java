package O3;

import B3.w;
import P3.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.i;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class b extends AbstractC2049D {

    /* renamed from: D, reason: collision with root package name */
    public static final Object f2314D = new Object();

    /* renamed from: E, reason: collision with root package name */
    public static final Object f2315E = new Object();

    /* renamed from: A, reason: collision with root package name */
    public final float f2316A;

    /* renamed from: B, reason: collision with root package name */
    public final float f2317B;

    /* renamed from: C, reason: collision with root package name */
    public final int f2318C;

    /* renamed from: n, reason: collision with root package name */
    public final Context f2319n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f2320o;

    /* renamed from: p, reason: collision with root package name */
    public final ExecutorService f2321p;

    /* renamed from: r, reason: collision with root package name */
    public final i f2323r;

    /* renamed from: v, reason: collision with root package name */
    public String f2327v;

    /* renamed from: x, reason: collision with root package name */
    public final float f2329x;

    /* renamed from: y, reason: collision with root package name */
    public final int f2330y;

    /* renamed from: z, reason: collision with root package name */
    public final int f2331z;

    /* renamed from: q, reason: collision with root package name */
    public final Handler f2322q = new Handler(Looper.getMainLooper());

    /* renamed from: s, reason: collision with root package name */
    public final LruCache f2324s = new LruCache(12);

    /* renamed from: t, reason: collision with root package name */
    public final HashSet f2325t = new HashSet(8);

    /* renamed from: u, reason: collision with root package name */
    public int f2326u = 0;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2328w = false;

    public b(ThemeStudioActivity themeStudioActivity, ArrayList arrayList, String str, ExecutorService executorService, i iVar) {
        this.f2319n = themeStudioActivity.getApplicationContext();
        this.f2320o = new ArrayList(arrayList);
        this.f2327v = str;
        this.f2321p = executorService;
        this.f2323r = iVar;
        float f6 = themeStudioActivity.getResources().getDisplayMetrics().density;
        this.f2329x = 12.0f * f6;
        this.f2330y = android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_glass_selected_border);
        this.f2331z = android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_thumb_border_inactive);
        this.f2316A = Math.max(2.0f, 2.2f * f6);
        this.f2317B = Math.max(1.0f, f6 * 0.9f);
        this.f2318C = android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_thumb_check_bg);
        r();
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f2320o.size();
    }

    @Override // r0.AbstractC2049D
    public final long d(int i6) {
        return ((l) this.f2320o.get(i6)).f2536a.hashCode();
    }

    @Override // r0.AbstractC2049D
    public final void k(e0 e0Var, int i6, List list) {
        boolean z5;
        a aVar = (a) e0Var;
        if (!list.isEmpty()) {
            boolean contains = list.contains(f2314D);
            ArrayList arrayList = this.f2320o;
            boolean z6 = true;
            if (contains) {
                s(aVar, TextUtils.equals(((l) arrayList.get(i6)).f2536a, this.f2327v));
                z5 = true;
            } else {
                z5 = false;
            }
            if (list.contains(f2315E)) {
                Bitmap bitmap = (Bitmap) this.f2324s.get(((l) arrayList.get(i6)).f2536a);
                if (bitmap != null && !bitmap.isRecycled()) {
                    aVar.f2311F.setImageBitmap(bitmap);
                }
            } else {
                z6 = z5;
            }
            if (z6) {
                return;
            }
        }
        j(aVar, i6);
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new a(Up.g(viewGroup, R.layout.item_popular_theme, viewGroup, false), this.f2329x, this.f2318C);
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
        a aVar = (a) e0Var;
        aVar.f2313H = null;
        aVar.f2311F.setImageDrawable(null);
    }

    public final void s(a aVar, boolean z5) {
        float f6;
        int i6;
        int i7;
        if (z5) {
            f6 = this.f2316A;
        } else {
            f6 = this.f2317B;
        }
        if (z5) {
            i6 = this.f2330y;
        } else {
            i6 = this.f2331z;
        }
        aVar.f2310E.b(i6, f6);
        if (z5) {
            i7 = 0;
        } else {
            i7 = 8;
        }
        aVar.f2312G.setVisibility(i7);
    }

    @Override // r0.AbstractC2049D
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void j(a aVar, int i6) {
        a aVar2;
        l lVar = (l) this.f2320o.get(i6);
        String str = aVar.f2313H;
        String str2 = lVar.f2536a;
        aVar.f2313H = str2;
        s(aVar, TextUtils.equals(str2, this.f2327v));
        LruCache lruCache = this.f2324s;
        String str3 = lVar.f2536a;
        Bitmap bitmap = (Bitmap) lruCache.get(str3);
        ImageView imageView = aVar.f2311F;
        if (bitmap != null && !bitmap.isRecycled()) {
            imageView.setImageBitmap(bitmap);
        } else {
            if (!TextUtils.equals(str, str3)) {
                imageView.setImageDrawable(null);
            }
            String str4 = lVar.e;
            if (!this.f2328w) {
                ExecutorService executorService = this.f2321p;
                if (!executorService.isShutdown()) {
                    HashSet hashSet = this.f2325t;
                    String str5 = lVar.f2536a;
                    if (hashSet.add(str5)) {
                        try {
                            aVar2 = aVar;
                        } catch (Throwable unused) {
                            aVar2 = aVar;
                        }
                        try {
                            executorService.execute(new D3.l(this, this.f2326u, str5, str4, aVar2));
                        } catch (Throwable unused2) {
                            hashSet.remove(str5);
                            aVar2.f23681k.setOnClickListener(new w(7, this, lVar));
                        }
                        aVar2.f23681k.setOnClickListener(new w(7, this, lVar));
                    }
                }
            }
        }
        aVar2 = aVar;
        aVar2.f23681k.setOnClickListener(new w(7, this, lVar));
    }

    public final void u(String str) {
        if (!TextUtils.equals(this.f2327v, str)) {
            String str2 = this.f2327v;
            this.f2327v = str;
            int i6 = 0;
            while (true) {
                ArrayList arrayList = this.f2320o;
                if (i6 < arrayList.size()) {
                    String str3 = ((l) arrayList.get(i6)).f2536a;
                    if (TextUtils.equals(str3, str2) || TextUtils.equals(str3, str)) {
                        this.f23586k.d(i6, 1, f2314D);
                    }
                    i6++;
                } else {
                    return;
                }
            }
        }
    }
}
