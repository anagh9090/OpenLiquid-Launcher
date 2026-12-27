package A3;

import B1.InterfaceC0050x;
import B1.J0;
import B1.L0;
import B1.M0;
import D.u;
import E1.k;
import J0.j;
import J0.n;
import K0.m;
import O.S;
import V1.o;
import V1.y;
import Z0.C0145a;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.OverScroller;
import androidx.activity.ComponentActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.AnimationAnimationListenerC0187d;
import androidx.fragment.app.B;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l;
import androidx.lifecycle.x;
import androidx.viewpager.widget.ViewPager;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.gms.internal.ads.C0431ad;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.InterfaceC0316Kc;
import com.google.android.gms.internal.ads.J9;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcherios.customui.SpinView;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import com.luutinhit.launcherios.wallpaper.WallpaperCropView;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f143k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f144l;

    public /* synthetic */ h(int i6, Object obj) {
        this.f143k = i6;
        this.f144l = obj;
    }

    private final void a() {
        Object obj;
        synchronized (((x) this.f144l).f6304a) {
            obj = ((x) this.f144l).f6308f;
            ((x) this.f144l).f6308f = x.f6303k;
        }
        ((x) this.f144l).e(obj);
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Bitmap bitmap;
        boolean z5;
        View findDrawerWithGravity;
        int width;
        int i6 = 5;
        int i7 = 0;
        Object[] objArr = 0;
        switch (this.f143k) {
            case 0:
                ((i) this.f144l).l(0);
                return;
            case 1:
                InterfaceC0050x interfaceC0050x = ((J0) this.f144l).f321k.f322k;
                if (interfaceC0050x != null) {
                    try {
                        interfaceC0050x.D(1);
                        return;
                    } catch (RemoteException unused) {
                        k.j(5);
                        return;
                    }
                }
                return;
            case 2:
                InterfaceC0050x interfaceC0050x2 = ((L0) this.f144l).f323k;
                if (interfaceC0050x2 != null) {
                    try {
                        interfaceC0050x2.D(1);
                        return;
                    } catch (RemoteException unused2) {
                        k.j(5);
                        return;
                    }
                }
                return;
            case 3:
                J9 j9 = ((M0) this.f144l).f324k;
                if (j9 != null) {
                    try {
                        j9.I1(Collections.EMPTY_LIST);
                        return;
                    } catch (RemoteException unused3) {
                        k.j(5);
                        return;
                    }
                }
                return;
            case 4:
                InterfaceC0316Kc interfaceC0316Kc = (InterfaceC0316Kc) this.f144l;
                if (interfaceC0316Kc != null) {
                    try {
                        interfaceC0316Kc.D(1);
                        return;
                    } catch (RemoteException e) {
                        k.i("#007 Could not call remote method.", e);
                        return;
                    }
                }
                return;
            case 5:
                WidgetsContainerView widgetsContainerView = (WidgetsContainerView) this.f144l;
                Rect rect = new Rect(0, 0, 0, 0);
                Rect rect2 = widgetsContainerView.f19408b0;
                if (!rect.equals(rect2)) {
                    rect2.set(rect);
                    widgetsContainerView.setPadding(0, rect.top, 0, rect.bottom);
                    widgetsContainerView.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
            case 6:
                ((D1.b) this.f144l).r();
                return;
            case 7:
                ViewPager viewPager = (ViewPager) this.f144l;
                viewPager.setScrollState(0);
                viewPager.p();
                return;
            case 8:
                WeakHashMap weakHashMap = S.f2213a;
                SpinView spinView = (SpinView) this.f144l;
                if (!spinView.isAttachedToWindow()) {
                    try {
                        spinView.f20270A.quit();
                        return;
                    } catch (Exception e4) {
                        int i8 = SpinView.f20269D;
                        e4.getMessage();
                        return;
                    }
                }
                spinView.f20288z = (spinView.f20288z + 1) % Integer.MAX_VALUE;
                spinView.postInvalidate();
                Handler handler = spinView.f20271B;
                int i9 = SpinView.f20269D;
                handler.postDelayed(this, 20);
                return;
            case 9:
                Worker worker = (Worker) this.f144l;
                try {
                    worker.f6584p.j(worker.doWork());
                    return;
                } catch (Throwable th) {
                    worker.f6584p.k(th);
                    return;
                }
            case 10:
                SearchViewLayout searchViewLayout = (SearchViewLayout) this.f144l;
                EditText editText = searchViewLayout.f20361q;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        str = text.toString().trim();
                    } else {
                        str = "";
                    }
                    M3.k kVar = searchViewLayout.f20345K;
                    if (kVar != null) {
                        kVar.f2163u.filter(str);
                    }
                    M3.h hVar = searchViewLayout.f20367w;
                    if (hVar != null) {
                        hVar.f2153v.filter(str);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                M3.c cVar = (M3.c) this.f144l;
                if (!cVar.g) {
                    if (cVar.f2131h) {
                        cVar.f2132i = true;
                        return;
                    }
                    long j6 = cVar.f2133j;
                    cVar.f2131h = true;
                    cVar.f2127b.execute(new M3.b(this, j6));
                    return;
                }
                return;
            case 12:
                R.e eVar = (R.e) this.f144l;
                if (eVar.f2851y) {
                    boolean z6 = eVar.f2849w;
                    R.a aVar = eVar.f2837k;
                    if (z6) {
                        eVar.f2849w = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.e = currentAnimationTimeMillis;
                        aVar.g = -1L;
                        aVar.f2832f = currentAnimationTimeMillis;
                        aVar.f2833h = 0.5f;
                    }
                    if ((aVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.g + aVar.f2834i) || !eVar.h()) {
                        eVar.f2851y = false;
                        return;
                    }
                    boolean z7 = eVar.f2850x;
                    ListView listView = eVar.f2839m;
                    if (z7) {
                        eVar.f2850x = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (aVar.f2832f != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a6 = aVar.a(currentAnimationTimeMillis2);
                        long j7 = currentAnimationTimeMillis2 - aVar.f2832f;
                        aVar.f2832f = currentAnimationTimeMillis2;
                        eVar.f2836A.scrollListBy((int) (((float) j7) * ((a6 * 4.0f) + ((-4.0f) * a6 * a6)) * aVar.f2831d));
                        WeakHashMap weakHashMap2 = S.f2213a;
                        listView.postOnAnimation(this);
                        return;
                    }
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                return;
            case 13:
                WallpaperCropView wallpaperCropView = (WallpaperCropView) this.f144l;
                if (wallpaperCropView.f20743y && (bitmap = wallpaperCropView.f20736r) != null && !bitmap.isRecycled()) {
                    OverScroller overScroller = wallpaperCropView.f20732n;
                    if (overScroller.computeScrollOffset()) {
                        int currX = overScroller.getCurrX();
                        int currY = overScroller.getCurrY();
                        int i10 = currX - wallpaperCropView.f20741w;
                        int i11 = currY - wallpaperCropView.f20742x;
                        wallpaperCropView.f20741w = currX;
                        wallpaperCropView.f20742x = currY;
                        if (i10 != 0 || i11 != 0) {
                            wallpaperCropView.f20729k.postTranslate(i10, i11);
                            wallpaperCropView.d();
                            wallpaperCropView.g();
                            wallpaperCropView.invalidate();
                        }
                        wallpaperCropView.postOnAnimation(this);
                        return;
                    }
                    wallpaperCropView.f20743y = false;
                    wallpaperCropView.g();
                    return;
                }
                wallpaperCropView.f20743y = false;
                return;
            case 14:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f144l;
                String b2 = constraintTrackingWorker.getInputData().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                if (TextUtils.isEmpty(b2)) {
                    n c6 = n.c();
                    int i12 = ConstraintTrackingWorker.f6666u;
                    c6.b(new Throwable[0]);
                    constraintTrackingWorker.f6670s.j(new j());
                    return;
                }
                ListenableWorker a7 = constraintTrackingWorker.getWorkerFactory().a(constraintTrackingWorker.getApplicationContext(), b2, constraintTrackingWorker.f6667p);
                constraintTrackingWorker.f6671t = a7;
                if (a7 == null) {
                    n c7 = n.c();
                    int i13 = ConstraintTrackingWorker.f6666u;
                    c7.a(new Throwable[0]);
                    constraintTrackingWorker.f6670s.j(new j());
                    return;
                }
                Q0.i h6 = m.Z(constraintTrackingWorker.getApplicationContext()).f1846m.t().h(constraintTrackingWorker.getId().toString());
                if (h6 == null) {
                    constraintTrackingWorker.f6670s.j(new j());
                    return;
                }
                N0.c cVar2 = new N0.c(constraintTrackingWorker.getApplicationContext(), constraintTrackingWorker.getTaskExecutor(), constraintTrackingWorker);
                cVar2.c(Collections.singletonList(h6));
                if (cVar2.a(constraintTrackingWorker.getId().toString())) {
                    n c8 = n.c();
                    int i14 = ConstraintTrackingWorker.f6666u;
                    c8.a(new Throwable[0]);
                    try {
                        W2.a startWork = constraintTrackingWorker.f6671t.startWork();
                        startWork.a(new A1.d(constraintTrackingWorker, startWork, 19, objArr == true ? 1 : 0), constraintTrackingWorker.getBackgroundExecutor());
                        return;
                    } catch (Throwable th2) {
                        n c9 = n.c();
                        int i15 = ConstraintTrackingWorker.f6666u;
                        c9.a(th2);
                        synchronized (constraintTrackingWorker.f6668q) {
                            try {
                                if (constraintTrackingWorker.f6669r) {
                                    n.c().a(new Throwable[0]);
                                    constraintTrackingWorker.f6670s.j(new Object());
                                } else {
                                    constraintTrackingWorker.f6670s.j(new j());
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                }
                n c10 = n.c();
                int i16 = ConstraintTrackingWorker.f6666u;
                c10.a(new Throwable[0]);
                constraintTrackingWorker.f6670s.j(new Object());
                return;
            case 15:
                ((V.e) this.f144l).p(0);
                return;
            case 16:
                ((o) this.f144l).e();
                return;
            case 17:
                U1.c cVar3 = ((o) ((I0.j) this.f144l).f1536l).f3721l;
                cVar3.c(cVar3.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 18:
                ((y) this.f144l).f3758r.j(new T1.b(4));
                return;
            case 19:
                Process.setThreadPriority(10);
                ((Runnable) this.f144l).run();
                return;
            case 20:
                C0431ad c0431ad = (C0431ad) this.f144l;
                c0431ad.getClass();
                while (true) {
                    try {
                        c0431ad.b((C0145a) ((ReferenceQueue) c0431ad.f11334n).remove());
                    } catch (InterruptedException unused4) {
                        Thread.currentThread().interrupt();
                    }
                }
            case C0898l7.zzm /* 21 */:
                try {
                    ComponentActivity.x((ComponentActivity) this.f144l);
                    return;
                } catch (IllegalStateException e6) {
                    if (TextUtils.equals(e6.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        return;
                    } else {
                        throw e6;
                    }
                }
            case 22:
                androidx.drawerlayout.widget.g gVar = (androidx.drawerlayout.widget.g) this.f144l;
                int i17 = gVar.f5948b.f3626o;
                int i18 = gVar.f5947a;
                if (i18 == 3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                DrawerLayout drawerLayout = gVar.f5950d;
                if (z5) {
                    findDrawerWithGravity = drawerLayout.findDrawerWithGravity(3);
                    if (findDrawerWithGravity != null) {
                        i7 = -findDrawerWithGravity.getWidth();
                    }
                    width = i7 + i17;
                } else {
                    findDrawerWithGravity = drawerLayout.findDrawerWithGravity(5);
                    width = drawerLayout.getWidth() - i17;
                }
                if (findDrawerWithGravity != null) {
                    if (((z5 && findDrawerWithGravity.getLeft() < width) || (!z5 && findDrawerWithGravity.getLeft() > width)) && drawerLayout.getDrawerLockMode(findDrawerWithGravity) == 0) {
                        androidx.drawerlayout.widget.e eVar2 = (androidx.drawerlayout.widget.e) findDrawerWithGravity.getLayoutParams();
                        gVar.f5948b.s(findDrawerWithGravity, width, findDrawerWithGravity.getTop());
                        eVar2.f5940c = true;
                        drawerLayout.invalidate();
                        if (i18 != 3) {
                            i6 = 3;
                        }
                        View findDrawerWithGravity2 = drawerLayout.findDrawerWithGravity(i6);
                        if (findDrawerWithGravity2 != null) {
                            drawerLayout.closeDrawer(findDrawerWithGravity2);
                        }
                        drawerLayout.cancelChildViewTouch();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                AnimationAnimationListenerC0187d animationAnimationListenerC0187d = (AnimationAnimationListenerC0187d) this.f144l;
                animationAnimationListenerC0187d.f6129k.endViewTransition(animationAnimationListenerC0187d.f6130l);
                animationAnimationListenerC0187d.f6131m.c();
                return;
            case 24:
                DialogInterfaceOnCancelListenerC0195l dialogInterfaceOnCancelListenerC0195l = (DialogInterfaceOnCancelListenerC0195l) this.f144l;
                dialogInterfaceOnCancelListenerC0195l.f6147d0.onDismiss(dialogInterfaceOnCancelListenerC0195l.f6154l0);
                return;
            case 25:
                ((B) this.f144l).t(true);
                return;
            case 26:
                a();
                return;
            case 27:
                androidx.media.a aVar2 = (androidx.media.a) this.f144l;
                aVar2.f6327d.f6321l.remove(((Messenger) aVar2.f6325b.f1536l).getBinder());
                return;
            case 28:
                com.bumptech.glide.o oVar = (com.bumptech.glide.o) this.f144l;
                oVar.f6895m.f(oVar);
                return;
            default:
                Thread.currentThread();
                u uVar = (u) this.f144l;
                uVar.getClass();
                uVar.d();
                return;
        }
    }
}
