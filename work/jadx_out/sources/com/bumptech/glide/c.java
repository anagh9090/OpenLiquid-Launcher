package com.bumptech.glide;

import a1.C0156f;
import a1.C0157g;
import a1.InterfaceC0151a;
import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Looper;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.B;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import b1.C0218e;
import b1.C0219f;
import com.bumptech.glide.module.AppGlideModule;
import com.google.android.gms.ads.internal.util.x;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k0.AbstractC1854a;
import r.C2039e;

/* loaded from: classes.dex */
public final class c implements ComponentCallbacks2 {

    /* renamed from: r, reason: collision with root package name */
    public static volatile c f6753r;

    /* renamed from: s, reason: collision with root package name */
    public static volatile boolean f6754s;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0151a f6755k;

    /* renamed from: l, reason: collision with root package name */
    public final C0218e f6756l;

    /* renamed from: m, reason: collision with root package name */
    public final g f6757m;

    /* renamed from: n, reason: collision with root package name */
    public final C0156f f6758n;

    /* renamed from: o, reason: collision with root package name */
    public final com.bumptech.glide.manager.p f6759o;

    /* renamed from: p, reason: collision with root package name */
    public final com.bumptech.glide.manager.d f6760p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f6761q = new ArrayList();

    public c(Context context, Z0.m mVar, C0218e c0218e, InterfaceC0151a interfaceC0151a, C0156f c0156f, com.bumptech.glide.manager.p pVar, com.bumptech.glide.manager.d dVar, int i6, b bVar, C2039e c2039e, List list, List list2, AppGlideModule appGlideModule, I0.j jVar) {
        this.f6755k = interfaceC0151a;
        this.f6758n = c0156f;
        this.f6756l = c0218e;
        this.f6759o = pVar;
        this.f6760p = dVar;
        this.f6757m = new g(context, c0156f, new V0.b(this, list2, appGlideModule), new com.bumptech.glide.manager.e(19), bVar, c2039e, list, mVar, jVar, i6);
    }

    public static c b(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f6753r == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                Log.isLoggable("Glide", 5);
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
            } catch (InstantiationException e4) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
            } catch (NoSuchMethodException e6) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e7);
            }
            synchronized (c.class) {
                if (f6753r == null) {
                    if (!f6754s) {
                        f6754s = true;
                        try {
                            d(context, generatedAppGlideModule);
                            f6754s = false;
                        } catch (Throwable th) {
                            f6754s = false;
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                }
            }
        }
        return f6753r;
    }

    public static com.bumptech.glide.manager.p c(Context context) {
        s1.f.c(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).f6759o;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [com.google.android.gms.ads.internal.util.x, b1.e] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object, c1.b] */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.lang.Object, c1.b] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Object, c1.b] */
    /* JADX WARN: Type inference failed for: r7v6, types: [I2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, c1.b] */
    public static void d(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        List list;
        ApplicationInfo applicationInfo;
        int i6;
        float f6;
        int i7;
        int i8 = 0;
        f fVar = new f();
        Context applicationContext = context.getApplicationContext();
        List list2 = Collections.EMPTY_LIST;
        com.bumptech.glide.manager.o oVar = null;
        if (generatedAppGlideModule != null && !generatedAppGlideModule.isManifestParsingEnabled()) {
            list = list2;
        } else {
            Log.isLoggable("ManifestParser", 3);
            ArrayList arrayList = new ArrayList();
            try {
                applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.isLoggable("ManifestParser", 6);
            }
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Objects.toString(applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        android.support.v4.media.session.i.z(str);
                        throw null;
                    }
                }
                Log.isLoggable("ManifestParser", 3);
                list = arrayList;
            }
            Log.isLoggable("ManifestParser", 3);
            list = arrayList;
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.getExcludedModuleClasses().isEmpty()) {
            generatedAppGlideModule.getExcludedModuleClasses();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw AbstractC1854a.m(it);
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                throw AbstractC1854a.m(it2);
            }
        }
        if (generatedAppGlideModule != null) {
            oVar = generatedAppGlideModule.getRequestManagerFactory();
        }
        fVar.f6778n = oVar;
        Iterator it3 = list.iterator();
        if (!it3.hasNext()) {
            if (generatedAppGlideModule != null) {
                generatedAppGlideModule.applyOptions(applicationContext, fVar);
            }
            if (fVar.g == null) {
                ?? obj = new Object();
                if (c1.e.f6715m == 0) {
                    c1.e.f6715m = Math.min(4, Runtime.getRuntime().availableProcessors());
                }
                int i9 = c1.e.f6715m;
                if (!TextUtils.isEmpty("source")) {
                    fVar.g = new c1.e(new ThreadPoolExecutor(i9, i9, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new c1.c(obj, "source", false)));
                } else {
                    throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
                }
            }
            if (fVar.f6772h == null) {
                int i10 = c1.e.f6715m;
                ?? obj2 = new Object();
                if (!TextUtils.isEmpty("disk-cache")) {
                    fVar.f6772h = new c1.e(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new c1.c(obj2, "disk-cache", true)));
                } else {
                    throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
                }
            }
            if (fVar.f6779o == null) {
                if (c1.e.f6715m == 0) {
                    c1.e.f6715m = Math.min(4, Runtime.getRuntime().availableProcessors());
                }
                if (c1.e.f6715m >= 4) {
                    i7 = 2;
                } else {
                    i7 = 1;
                }
                ?? obj3 = new Object();
                if (!TextUtils.isEmpty("animation")) {
                    fVar.f6779o = new c1.e(new ThreadPoolExecutor(i7, i7, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new c1.c(obj3, "animation", true)));
                } else {
                    throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
                }
            }
            if (fVar.f6774j == null) {
                C0219f c0219f = new C0219f(applicationContext);
                ?? obj4 = new Object();
                Context context2 = c0219f.f6683a;
                ActivityManager activityManager = c0219f.f6684b;
                if (activityManager.isLowRamDevice()) {
                    i6 = 2097152;
                } else {
                    i6 = 4194304;
                }
                obj4.f1555c = i6;
                float memoryClass = activityManager.getMemoryClass() * 1048576;
                if (activityManager.isLowRamDevice()) {
                    f6 = 0.33f;
                } else {
                    f6 = 0.4f;
                }
                int round = Math.round(memoryClass * f6);
                DisplayMetrics displayMetrics = (DisplayMetrics) c0219f.f6685c.f21401l;
                float f7 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
                float f8 = c0219f.f6686d;
                int round2 = Math.round(f7 * f8);
                int round3 = Math.round(f7 * 2.0f);
                int i11 = round - i6;
                if (round3 + round2 <= i11) {
                    obj4.f1554b = round3;
                    obj4.f1553a = round2;
                } else {
                    float f9 = i11 / (f8 + 2.0f);
                    obj4.f1554b = Math.round(f9 * 2.0f);
                    obj4.f1553a = Math.round(f9 * f8);
                }
                if (Log.isLoggable("MemorySizeCalculator", 3)) {
                    Formatter.formatFileSize(context2, obj4.f1554b);
                    Formatter.formatFileSize(context2, obj4.f1553a);
                    Formatter.formatFileSize(context2, i6);
                    Formatter.formatFileSize(context2, round);
                    activityManager.getMemoryClass();
                    activityManager.isLowRamDevice();
                }
                fVar.f6774j = obj4;
            }
            if (fVar.f6775k == null) {
                fVar.f6775k = new com.bumptech.glide.manager.d(i8);
            }
            if (fVar.f6770d == null) {
                int i12 = fVar.f6774j.f1553a;
                if (i12 > 0) {
                    fVar.f6770d = new C0157g(i12);
                } else {
                    fVar.f6770d = new P2.e(22);
                }
            }
            if (fVar.e == null) {
                fVar.e = new C0156f(fVar.f6774j.f1555c);
            }
            if (fVar.f6771f == null) {
                fVar.f6771f = new x(2, fVar.f6774j.f1554b);
            }
            if (fVar.f6773i == null) {
                fVar.f6773i = new androidx.media.j(applicationContext);
            }
            if (fVar.f6769c == null) {
                fVar.f6769c = new Z0.m(fVar.f6771f, fVar.f6773i, fVar.f6772h, fVar.g, new c1.e(new ThreadPoolExecutor(0, Integer.MAX_VALUE, c1.e.f6714l, TimeUnit.MILLISECONDS, new SynchronousQueue(), new c1.c(new Object(), "source-unlimited", false))), fVar.f6779o);
            }
            List list3 = fVar.f6780p;
            if (list3 == null) {
                fVar.f6780p = Collections.EMPTY_LIST;
            } else {
                fVar.f6780p = Collections.unmodifiableList(list3);
            }
            J0.f fVar2 = fVar.f6768b;
            fVar2.getClass();
            I0.j jVar = new I0.j(fVar2);
            c cVar = new c(applicationContext, fVar.f6769c, fVar.f6771f, fVar.f6770d, fVar.e, new com.bumptech.glide.manager.p(fVar.f6778n), fVar.f6775k, fVar.f6776l, fVar.f6777m, fVar.f6767a, fVar.f6780p, list, generatedAppGlideModule, jVar);
            applicationContext.registerComponentCallbacks(cVar);
            f6753r = cVar;
            return;
        }
        throw AbstractC1854a.m(it3);
    }

    public static o g(Context context) {
        return c(context).c(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v26, types: [android.view.View] */
    public static o h(ImageView imageView) {
        boolean z5;
        boolean z6;
        boolean z7;
        View view;
        com.bumptech.glide.manager.p c6 = c(imageView.getContext());
        c6.getClass();
        char[] cArr = s1.m.f23994a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return c6.c(imageView.getContext().getApplicationContext());
        }
        s1.f.c(imageView.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity a6 = com.bumptech.glide.manager.p.a(imageView.getContext());
        if (a6 == null) {
            return c6.c(imageView.getContext().getApplicationContext());
        }
        if (a6 instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) a6;
            C2039e c2039e = c6.f6869m;
            c2039e.clear();
            com.bumptech.glide.manager.p.b(fragmentActivity.B().f6010c.w(), c2039e);
            View findViewById = fragmentActivity.findViewById(R.id.content);
            androidx.fragment.app.o oVar = null;
            for (ImageView imageView2 = imageView; !imageView2.equals(findViewById) && (oVar = (androidx.fragment.app.o) c2039e.get(imageView2)) == null && (imageView2.getParent() instanceof View); imageView2 = (View) imageView2.getParent()) {
            }
            c2039e.clear();
            if (oVar != null) {
                s1.f.c(oVar.m(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6) {
                    return c6.c(oVar.m().getApplicationContext());
                }
                if (oVar.d() != null) {
                    c6.f6870n.a(oVar.d());
                }
                B l2 = oVar.l();
                Context m5 = oVar.m();
                c b2 = b(m5.getApplicationContext());
                t tVar = oVar.f6192W;
                if (oVar.f6173D != null && oVar.f6208v && !oVar.f6179J && (view = oVar.f6185P) != null && view.getWindowToken() != null && oVar.f6185P.getVisibility() == 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                return c6.f6871o.a(m5, b2, tVar, l2, z7);
            }
            return c6.d(fragmentActivity);
        }
        return c6.c(imageView.getContext().getApplicationContext());
    }

    public final void a() {
        s1.m.a();
        this.f6756l.g(0L);
        this.f6755k.f();
        this.f6758n.a();
    }

    public final void e(int i6) {
        s1.m.a();
        synchronized (this.f6761q) {
            try {
                ArrayList arrayList = this.f6761q;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ((o) obj).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6756l.j(i6);
        this.f6755k.d(i6);
        this.f6758n.i(i6);
    }

    public final void f(o oVar) {
        synchronized (this.f6761q) {
            try {
                if (this.f6761q.contains(oVar)) {
                    this.f6761q.remove(oVar);
                } else {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        a();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
        e(i6);
    }
}
