package g2;

import A1.p;
import G.n;
import V1.C0135d;
import V1.k;
import V1.v;
import V1.z;
import W1.w;
import Z0.m;
import a1.C0156f;
import a1.InterfaceC0151a;
import android.animation.ValueAnimator;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.B;
import androidx.fragment.app.C0188e;
import androidx.fragment.app.D;
import androidx.fragment.app.H;
import androidx.fragment.app.o;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.J;
import androidx.lifecycle.LifecycleService;
import androidx.lifecycle.t;
import androidx.media.j;
import androidx.work.OverwritingInputMerger;
import androidx.work.impl.WorkDatabase_Impl;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.gms.ads.internal.util.G;
import com.google.android.gms.internal.ads.C7;
import com.google.android.gms.internal.ads.Xs;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.I2;
import com.luutinhit.launcher6.InterfaceC1630n2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.P0;
import com.luutinhit.launcher6.RunnableC1550a;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.compat.q;
import d1.C1708b;
import g1.C1755d;
import j2.i;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import k1.C1857b;
import m.C1944x;
import m.N;
import m2.C1949a;
import m2.h;
import r2.l;
import s1.C2110a;
import s2.AbstractC2111a;
import s3.C2112a;
import s3.C2113b;
import x0.C2230j;

/* loaded from: classes.dex */
public final class e implements Q1.a, Q.g, T0.a, K.b, I2, InterfaceC1630n2, l1.a, k {

    /* renamed from: o, reason: collision with root package name */
    public static e f21494o;

    /* renamed from: p, reason: collision with root package name */
    public static e f21495p;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21496k;

    /* renamed from: l, reason: collision with root package name */
    public Object f21497l;

    /* renamed from: m, reason: collision with root package name */
    public Object f21498m;

    /* renamed from: n, reason: collision with root package name */
    public Object f21499n;

    public /* synthetic */ e(int i6, boolean z5) {
        this.f21496k = i6;
    }

    public static e C(Context context, AttributeSet attributeSet, int[] iArr) {
        return new e(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static e E(Context context, AttributeSet attributeSet, int[] iArr, int i6) {
        return new e(context, context.obtainStyledAttributes(attributeSet, iArr, i6, 0));
    }

    public static final SharedPreferences L(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    public static final void M(Context context) {
        SharedPreferences L5 = L(context);
        if (!L5.edit().putLong("app_set_id_last_used_time", System.currentTimeMillis()).commit()) {
            String valueOf = String.valueOf(context.getPackageName());
            if (valueOf.length() != 0) {
                "Failed to store app set ID last used time for App ".concat(valueOf);
            }
            throw new Exception("Failed to store the app set ID last used time.");
        }
    }

    public void A(H h6) {
        o oVar = h6.f6073c;
        String str = oVar.f6202p;
        HashMap hashMap = (HashMap) this.f21498m;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(oVar.f6202p, h6);
        if (B.A(2)) {
            oVar.toString();
        }
    }

    public void B(H h6) {
        o oVar = h6.f6073c;
        if (oVar.f6181L) {
            ((D) this.f21499n).b(oVar);
        }
        if (((H) ((HashMap) this.f21498m).put(oVar.f6202p, null)) != null && B.A(2)) {
            oVar.toString();
        }
    }

    @Override // V1.k
    public void D(Object obj, Object obj2) {
        boolean z5;
        C1949a c1949a = (C1949a) this.f21497l;
        C1708b c1708b = (C1708b) this.f21498m;
        i iVar = (i) this.f21499n;
        r2.g gVar = (r2.g) obj2;
        c1949a.getClass();
        h hVar = new h(0, c1949a, gVar);
        if (c1708b != null) {
            j jVar = new j(20, new g(25, c1949a, hVar));
            T0.b bVar = r2.h.f23887a;
            l lVar = (l) c1708b.f21053l;
            lVar.getClass();
            lVar.f23896b.h(new r2.i(bVar, jVar));
            lVar.l();
        }
        Looper mainLooper = Looper.getMainLooper();
        m2.o oVar = new m2.o(gVar);
        if (mainLooper == null) {
            if (Looper.myLooper() != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                mainLooper = Looper.myLooper();
            } else {
                throw new IllegalStateException("Can't create handler inside thread that has not called Looper.prepare()");
            }
        }
        String simpleName = h.class.getSimpleName();
        w.f(mainLooper, "Looper must not be null");
        V1.i iVar2 = new V1.i(mainLooper, hVar, simpleName);
        M.f fVar = new M.f(c1949a, iVar2);
        p pVar = new p(c1949a, fVar, hVar, oVar, iVar, iVar2);
        D1.g gVar2 = new D1.g(1);
        gVar2.f862c = pVar;
        gVar2.f863d = fVar;
        gVar2.e = iVar2;
        gVar2.f861b = 2437;
        V1.g gVar3 = (V1.g) iVar2.f3708c;
        w.f(gVar3, "Key must not be null");
        V1.i iVar3 = (V1.i) gVar2.e;
        int i6 = gVar2.f861b;
        g gVar4 = new g(gVar2, iVar3, i6);
        R0.f fVar2 = new R0.f(gVar2, gVar3);
        w.f((V1.g) iVar3.f3708c, "Listener has already been released.");
        C0135d c0135d = c1949a.f3545r;
        c0135d.getClass();
        r2.g gVar5 = new r2.g();
        c0135d.f(gVar5, i6, c1949a);
        z zVar = new z(new V1.w(gVar4, fVar2), gVar5);
        Xs xs = c0135d.f3702x;
        xs.sendMessage(xs.obtainMessage(8, new v(zVar, c0135d.f3697s.get(), c1949a)));
        gVar5.f23886a.b(new m2.g(gVar));
    }

    public void F(EnumC0209l enumC0209l) {
        J j6 = (J) this.f21499n;
        if (j6 != null) {
            j6.run();
        }
        J j7 = new J((t) this.f21497l, enumC0209l);
        this.f21499n = j7;
        ((Handler) this.f21498m).postAtFrontOfQueue(j7);
    }

    public void G() {
        ((TypedArray) this.f21498m).recycle();
    }

    public void H(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f21497l;
        workDatabase_Impl.b();
        Q0.e eVar = (Q0.e) this.f21499n;
        C2230j a6 = eVar.a();
        if (str == null) {
            a6.h(1);
        } else {
            a6.f(1, str);
        }
        workDatabase_Impl.c();
        try {
            a6.c();
            workDatabase_Impl.m();
        } finally {
            workDatabase_Impl.j();
            eVar.c(a6);
        }
    }

    public void K(String str, double d6, double d7) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i6 = 0;
        while (true) {
            arrayList = (ArrayList) this.f21497l;
            int size = arrayList.size();
            arrayList2 = (ArrayList) this.f21498m;
            arrayList3 = (ArrayList) this.f21499n;
            if (i6 >= size) {
                break;
            }
            double doubleValue = ((Double) arrayList3.get(i6)).doubleValue();
            double doubleValue2 = ((Double) arrayList2.get(i6)).doubleValue();
            if (d6 < doubleValue || (doubleValue == d6 && d7 < doubleValue2)) {
                break;
            } else {
                i6++;
            }
        }
        arrayList.add(i6, str);
        arrayList3.add(i6, Double.valueOf(d6));
        arrayList2.add(i6, Double.valueOf(d7));
    }

    @Override // Q.g
    public Object a() {
        return null;
    }

    @Override // Q.g
    public Uri b() {
        return (Uri) this.f21497l;
    }

    @Override // Q.g
    public Uri d() {
        return (Uri) this.f21499n;
    }

    @Override // l1.a
    public Z0.z e(Z0.z zVar, X0.i iVar) {
        Drawable drawable = (Drawable) zVar.get();
        if (drawable instanceof BitmapDrawable) {
            return ((E1.h) this.f21498m).e(C1755d.b((InterfaceC0151a) this.f21497l, ((BitmapDrawable) drawable).getBitmap()), iVar);
        }
        if (drawable instanceof C1857b) {
            return ((l1.c) this.f21499n).e(zVar, iVar);
        }
        return null;
    }

    @Override // K.b
    public void f() {
        View view = (View) this.f21497l;
        view.clearAnimation();
        ((ViewGroup) this.f21498m).endViewTransition(view);
        ((C0188e) this.f21499n).c();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1630n2
    public boolean g(P0 p02, AbstractC1584i1 abstractC1584i1, ComponentName componentName) {
        if (((HashSet) this.f21497l).contains(componentName.getPackageName()) && abstractC1584i1.f18356A.equals((q) this.f21498m)) {
            ((HashSet) this.f21499n).add(componentName);
            return true;
        }
        return false;
    }

    @Override // Q.g
    public ClipDescription getDescription() {
        return (ClipDescription) this.f21498m;
    }

    @Override // Q1.a
    public l h() {
        r2.g gVar = new r2.g();
        ((ExecutorService) this.f21499n).execute(new A1.d(28, this, gVar));
        return gVar.f23886a;
    }

    public void i(o oVar) {
        if (!((ArrayList) this.f21497l).contains(oVar)) {
            synchronized (((ArrayList) this.f21497l)) {
                ((ArrayList) this.f21497l).add(oVar);
            }
            oVar.f6208v = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + oVar);
    }

    @Override // com.luutinhit.launcher6.I2
    public void j(RunnableC1550a runnableC1550a) {
        CellLayout cellLayout = (CellLayout) this.f21498m;
        Launcher launcher = (Launcher) this.f21499n;
        if (cellLayout != null) {
            Workspace workspace = launcher.getWorkspace();
            int indexOfChild = workspace.indexOfChild((CellLayout) this.f21498m);
            if (indexOfChild != workspace.getCurrentPage()) {
                workspace.n0(indexOfChild);
                return;
            }
            return;
        }
        launcher.getDragController().a();
    }

    public void k(int[] iArr, ValueAnimator valueAnimator) {
        P2.e eVar = new P2.e(iArr, valueAnimator);
        valueAnimator.addListener((B0.l) this.f21499n);
        ((ArrayList) this.f21497l).add(eVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J0.o, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, Q0.i] */
    /* JADX WARN: Type inference failed for: r3v14, types: [J0.c, java.lang.Object] */
    public J0.o l() {
        boolean z5;
        UUID uuid = (UUID) this.f21497l;
        Q0.i iVar = (Q0.i) this.f21498m;
        HashSet hashSet = (HashSet) this.f21499n;
        ?? obj = new Object();
        obj.f1773a = uuid;
        obj.f1774b = iVar;
        obj.f1775c = hashSet;
        J0.c cVar = iVar.f2683j;
        int i6 = Build.VERSION.SDK_INT;
        if ((i6 < 24 || cVar.f1757h.f1760a.size() <= 0) && !cVar.f1755d && !cVar.f1753b && (i6 < 23 || !cVar.f1754c)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (((Q0.i) this.f21498m).f2690q && z5) {
            throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
        }
        this.f21497l = UUID.randomUUID();
        Q0.i iVar2 = (Q0.i) this.f21498m;
        ?? obj2 = new Object();
        obj2.f2677b = 1;
        J0.g gVar = J0.g.f1762b;
        obj2.e = gVar;
        obj2.f2680f = gVar;
        obj2.f2683j = J0.c.f1751i;
        obj2.f2685l = 1;
        obj2.f2686m = 30000L;
        obj2.f2689p = -1L;
        obj2.f2691r = 1;
        obj2.f2676a = iVar2.f2676a;
        obj2.f2678c = iVar2.f2678c;
        obj2.f2677b = iVar2.f2677b;
        obj2.f2679d = iVar2.f2679d;
        obj2.e = new J0.g(iVar2.e);
        obj2.f2680f = new J0.g(iVar2.f2680f);
        obj2.g = iVar2.g;
        obj2.f2681h = iVar2.f2681h;
        obj2.f2682i = iVar2.f2682i;
        J0.c cVar2 = iVar2.f2683j;
        ?? obj3 = new Object();
        obj3.f1752a = 1;
        obj3.f1756f = -1L;
        obj3.g = -1L;
        obj3.f1757h = new J0.e();
        obj3.f1753b = cVar2.f1753b;
        obj3.f1754c = cVar2.f1754c;
        obj3.f1752a = cVar2.f1752a;
        obj3.f1755d = cVar2.f1755d;
        obj3.e = cVar2.e;
        obj3.f1757h = cVar2.f1757h;
        obj2.f2683j = obj3;
        obj2.f2684k = iVar2.f2684k;
        obj2.f2685l = iVar2.f2685l;
        obj2.f2686m = iVar2.f2686m;
        obj2.f2687n = iVar2.f2687n;
        obj2.f2688o = iVar2.f2688o;
        obj2.f2689p = iVar2.f2689p;
        obj2.f2690q = iVar2.f2690q;
        obj2.f2691r = iVar2.f2691r;
        this.f21498m = obj2;
        obj2.f2676a = ((UUID) this.f21497l).toString();
        return obj;
    }

    public int m(String str, String str2) {
        boolean z5;
        boolean z6 = false;
        if (str.length() > 0 && Character.isLetterOrDigit(str.codePointAt(0))) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (str2.length() > 0 && Character.isLetterOrDigit(str2.codePointAt(0))) {
            z6 = true;
        }
        if (z5 && !z6) {
            return -1;
        }
        if (!z5 && z6) {
            return 1;
        }
        return ((Collator) this.f21497l).compare(str, str2);
    }

    public Bitmap n(BitmapFactory.Options options) {
        switch (this.f21496k) {
            case 23:
                return BitmapFactory.decodeStream(new C2110a(s1.b.c((ByteBuffer) this.f21497l)), null, options);
            case 24:
                g1.w wVar = (g1.w) ((com.bumptech.glide.load.data.i) this.f21497l).f6831l;
                wVar.reset();
                return BitmapFactory.decodeStream(wVar, null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.i) this.f21499n).e().getFileDescriptor(), null, options);
        }
    }

    public void o(Runnable runnable) {
        ((R0.j) this.f21497l).execute(runnable);
    }

    public o p(String str) {
        H h6 = (H) ((HashMap) this.f21498m).get(str);
        if (h6 != null) {
            return h6.f6073c;
        }
        return null;
    }

    public o q(String str) {
        for (H h6 : ((HashMap) this.f21498m).values()) {
            if (h6 != null) {
                o oVar = h6.f6073c;
                if (!str.equals(oVar.f6202p)) {
                    oVar = oVar.f6174E.f6010c.q(str);
                }
                if (oVar != null) {
                    return oVar;
                }
            }
        }
        return null;
    }

    public ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (H h6 : ((HashMap) this.f21498m).values()) {
            if (h6 != null) {
                arrayList.add(h6);
            }
        }
        return arrayList;
    }

    public ColorStateList s(int i6) {
        int resourceId;
        ColorStateList p5;
        TypedArray typedArray = (TypedArray) this.f21498m;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0 && (p5 = c2.a.p((Context) this.f21497l, resourceId)) != null) {
            return p5;
        }
        return typedArray.getColorStateList(i6);
    }

    public Drawable t(int i6) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f21498m;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0) {
            return c2.a.q((Context) this.f21497l, resourceId);
        }
        return typedArray.getDrawable(i6);
    }

    public Drawable u(int i6) {
        int resourceId;
        Drawable f6;
        if (((TypedArray) this.f21498m).hasValue(i6) && (resourceId = ((TypedArray) this.f21498m).getResourceId(i6, 0)) != 0) {
            C1944x a6 = C1944x.a();
            Context context = (Context) this.f21497l;
            synchronized (a6) {
                f6 = a6.f22658a.f(resourceId, context, true);
            }
            return f6;
        }
        return null;
    }

    public Typeface v(int i6, int i7, N n2) {
        int resourceId = ((TypedArray) this.f21498m).getResourceId(i6, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.f21499n) == null) {
                this.f21499n = new TypedValue();
            }
            TypedValue typedValue = (TypedValue) this.f21499n;
            ThreadLocal threadLocal = n.f1239a;
            Context context = (Context) this.f21497l;
            if (context.isRestricted()) {
                return null;
            }
            return n.c(context, resourceId, typedValue, i7, n2, true, false);
        }
        return null;
    }

    public List w() {
        ArrayList arrayList;
        if (((ArrayList) this.f21497l).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f21497l)) {
            arrayList = new ArrayList((ArrayList) this.f21497l);
        }
        return arrayList;
    }

    public ImageHeaderParser$ImageType x() {
        switch (this.f21496k) {
            case 23:
                return e2.e.z((ArrayList) this.f21498m, s1.b.c((ByteBuffer) this.f21497l));
            case 24:
                g1.w wVar = (g1.w) ((com.bumptech.glide.load.data.i) this.f21497l).f6831l;
                wVar.reset();
                return e2.e.y((ArrayList) this.f21499n, wVar, (C0156f) this.f21498m);
            default:
                com.bumptech.glide.load.data.i iVar = (com.bumptech.glide.load.data.i) this.f21499n;
                C0156f c0156f = (C0156f) this.f21497l;
                ArrayList arrayList = (ArrayList) this.f21498m;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    X0.e eVar = (X0.e) arrayList.get(i6);
                    g1.w wVar2 = null;
                    try {
                        g1.w wVar3 = new g1.w(new FileInputStream(iVar.e().getFileDescriptor()), c0156f);
                        try {
                            ImageHeaderParser$ImageType c6 = eVar.c(wVar3);
                            wVar3.c();
                            iVar.e();
                            if (c6 != ImageHeaderParser$ImageType.UNKNOWN) {
                                return c6;
                            }
                        } catch (Throwable th) {
                            th = th;
                            wVar2 = wVar3;
                            if (wVar2 != null) {
                                wVar2.c();
                            }
                            iVar.e();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public Q0.d y(String str) {
        Q0.d dVar;
        s0.n g = s0.n.g(1, "SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?");
        if (str == null) {
            g.h(1);
        } else {
            g.f(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f21497l;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            int G4 = com.bumptech.glide.e.G(l2, "work_spec_id");
            int G5 = com.bumptech.glide.e.G(l2, "system_id");
            if (l2.moveToFirst()) {
                dVar = new Q0.d(l2.getString(G4), l2.getInt(G5));
            } else {
                dVar = null;
            }
            return dVar;
        } finally {
            l2.close();
            g.j();
        }
    }

    public void z(Q0.d dVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f21497l;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((Q0.b) this.f21498m).e(dVar);
            workDatabase_Impl.m();
        } finally {
            workDatabase_Impl.j();
        }
    }

    public e(C7 c7, Context context, Uri uri) {
        this.f21496k = 19;
        this.f21498m = c7;
        this.f21497l = context;
        this.f21499n = uri;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i6) {
        this.f21496k = i6;
        this.f21497l = obj;
        this.f21498m = obj2;
        this.f21499n = obj3;
    }

    public e(Context context, int i6) {
        this.f21496k = i6;
        switch (i6) {
            case 20:
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(e2.e.L(R.attr.materialCalendarStyle, context, com.google.android.material.datepicker.l.class.getCanonicalName()), AbstractC2111a.f24018o);
                com.google.android.material.datepicker.c.e(context, obtainStyledAttributes.getResourceId(3, 0));
                this.f21499n = com.google.android.material.datepicker.c.e(context, obtainStyledAttributes.getResourceId(1, 0));
                com.google.android.material.datepicker.c.e(context, obtainStyledAttributes.getResourceId(2, 0));
                com.google.android.material.datepicker.c.e(context, obtainStyledAttributes.getResourceId(4, 0));
                ColorStateList v5 = e5.b.v(context, obtainStyledAttributes, 6);
                this.f21497l = com.google.android.material.datepicker.c.e(context, obtainStyledAttributes.getResourceId(8, 0));
                com.google.android.material.datepicker.c.e(context, obtainStyledAttributes.getResourceId(7, 0));
                this.f21498m = com.google.android.material.datepicker.c.e(context, obtainStyledAttributes.getResourceId(9, 0));
                new Paint().setColor(v5.getDefaultColor());
                obtainStyledAttributes.recycle();
                return;
            case 29:
                this.f21497l = Collator.getInstance();
                this.f21498m = new C2112a(context, this);
                this.f21499n = new C2113b(0, this);
                return;
            default:
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                this.f21498m = newSingleThreadScheduledExecutor;
                this.f21499n = Executors.newSingleThreadExecutor();
                this.f21497l = context;
                newSingleThreadScheduledExecutor.scheduleAtFixedRate(new G(6, this), 0L, 86400L, TimeUnit.SECONDS);
                return;
        }
    }

    private final void I() {
    }

    private final void J() {
    }

    @Override // Q.g
    public void c() {
    }

    public e(Context context, E1.a aVar) {
        this.f21496k = 4;
        this.f21497l = context;
        this.f21498m = context.getPackageName();
        this.f21499n = aVar.f1050k;
    }

    public e(WorkDatabase_Impl workDatabase_Impl) {
        this.f21496k = 6;
        this.f21497l = workDatabase_Impl;
        this.f21498m = new Q0.b(workDatabase_Impl, 2);
        this.f21499n = new Q0.e(workDatabase_Impl, 0);
    }

    public e(LifecycleService lifecycleService) {
        this.f21496k = 17;
        this.f21497l = new t(lifecycleService);
        this.f21498m = new Handler();
    }

    public e(int i6) {
        this.f21496k = i6;
        switch (i6) {
            case 3:
                List list = Collections.EMPTY_LIST;
                this.f21497l = list;
                this.f21498m = list;
                return;
            case 8:
                String uuid = UUID.randomUUID().toString();
                this.f21498m = T4.v.e;
                this.f21499n = new ArrayList();
                this.f21497l = d5.i.c(uuid);
                return;
            case 16:
                this.f21497l = new ArrayList();
                this.f21498m = new HashMap();
                return;
            case 18:
                this.f21497l = new ArrayList();
                this.f21498m = new ArrayList();
                this.f21499n = new ArrayList();
                return;
            default:
                this.f21497l = new ArrayList();
                this.f21498m = null;
                this.f21499n = new B0.l(3, this);
                return;
        }
    }

    public e(ExecutorService executorService) {
        this.f21496k = 7;
        this.f21498m = new Handler(Looper.getMainLooper());
        this.f21499n = new T0.b(0, this);
        this.f21497l = new R0.j(executorService);
    }

    public e(Context context, TypedArray typedArray) {
        this.f21496k = 27;
        this.f21497l = context;
        this.f21498m = typedArray;
    }

    public e(Context context, LocationManager locationManager) {
        this.f21496k = 14;
        this.f21499n = new Object();
        this.f21497l = context;
        this.f21498m = locationManager;
    }

    public e(Class cls) {
        this.f21496k = 2;
        this.f21499n = new HashSet();
        this.f21497l = UUID.randomUUID();
        this.f21498m = new Q0.i(((UUID) this.f21497l).toString(), cls.getName());
        ((HashSet) this.f21499n).add(cls.getName());
        ((Q0.i) this.f21498m).f2679d = OverwritingInputMerger.class.getName();
    }

    public e(s1.j jVar, ArrayList arrayList, C0156f c0156f) {
        this.f21496k = 24;
        s1.f.c(c0156f, "Argument must not be null");
        this.f21498m = c0156f;
        s1.f.c(arrayList, "Argument must not be null");
        this.f21499n = arrayList;
        this.f21497l = new com.bumptech.glide.load.data.i(jVar, c0156f);
    }

    public e(I0.j jVar) {
        this.f21496k = 10;
        this.f21496k = 10;
        this.f21497l = jVar;
        this.f21498m = Choreographer.getInstance();
        this.f21499n = new X.a(this);
    }

    public e(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, C0156f c0156f) {
        this.f21496k = 25;
        s1.f.c(c0156f, "Argument must not be null");
        this.f21497l = c0156f;
        s1.f.c(arrayList, "Argument must not be null");
        this.f21498m = arrayList;
        this.f21499n = new com.bumptech.glide.load.data.i(parcelFileDescriptor);
    }

    public e(m mVar, o1.f fVar, Z0.q qVar) {
        this.f21496k = 13;
        this.f21499n = mVar;
        this.f21498m = fVar;
        this.f21497l = qVar;
    }
}
