package com.luutinhit.launcher6;

import android.view.View;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcher6.widget.view.SlidingUpWidgetsCellAppStyle;
import o3.ViewOnClickListenerC1988d;

/* loaded from: classes.dex */
public final class K1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17090k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int[] f17091l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f17092m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f17093n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f17094o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f17095p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f17096q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Launcher f17097r;

    public K1(Launcher launcher, int i6, int[] iArr, boolean z5, View view, boolean z6, boolean z7, boolean z8) {
        this.f17097r = launcher;
        this.f17090k = i6;
        this.f17091l = iArr;
        this.f17092m = z5;
        this.f17093n = view;
        this.f17094o = z6;
        this.f17095p = z7;
        this.f17096q = z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:8:0x0018, B:18:0x0033, B:23:0x005d, B:25:0x0061, B:26:0x0066, B:28:0x006a, B:29:0x006f, B:31:0x0075, B:33:0x0080, B:36:0x004c, B:38:0x0050, B:40:0x0054, B:42:0x003b, B:44:0x003f, B:46:0x0043), top: B:7:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:8:0x0018, B:18:0x0033, B:23:0x005d, B:25:0x0061, B:26:0x0066, B:28:0x006a, B:29:0x006f, B:31:0x0075, B:33:0x0080, B:36:0x004c, B:38:0x0050, B:40:0x0054, B:42:0x003b, B:44:0x003f, B:46:0x0043), top: B:7:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:8:0x0018, B:18:0x0033, B:23:0x005d, B:25:0x0061, B:26:0x0066, B:28:0x006a, B:29:0x006f, B:31:0x0075, B:33:0x0080, B:36:0x004c, B:38:0x0050, B:40:0x0054, B:42:0x003b, B:44:0x003f, B:46:0x0043), top: B:7:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:8:0x0018, B:18:0x0033, B:23:0x005d, B:25:0x0061, B:26:0x0066, B:28:0x006a, B:29:0x006f, B:31:0x0075, B:33:0x0080, B:36:0x004c, B:38:0x0050, B:40:0x0054, B:42:0x003b, B:44:0x003f, B:46:0x0043), top: B:7:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i6;
        ViewOnClickListenerC1988d viewOnClickListenerC1988d;
        com.luutinhit.launcher6.appslibrary.n nVar;
        WidgetsContainerView widgetsContainerView;
        SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle;
        n3.j jVar;
        n3.j jVar2;
        Launcher launcher = this.f17097r;
        i6 = launcher.mDarkModeSyncSeq;
        if (this.f17090k == i6 && !launcher.isFinishing() && !launcher.isDestroyed()) {
            try {
                int[] iArr = this.f17091l;
                int i7 = iArr[0];
                iArr[0] = i7 + 1;
                View view = this.f17093n;
                boolean z5 = this.f17095p;
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 == 3 && z5) {
                                launcher.a0(this.f17096q);
                                return;
                            }
                            return;
                        }
                        widgetsContainerView = launcher.mWidgetsView;
                        if (widgetsContainerView != null) {
                            widgetsContainerView.setDarkMode(launcher.isDarkMode);
                        }
                        slidingUpWidgetsCellAppStyle = launcher.mWidgetsAppStyle;
                        if (slidingUpWidgetsCellAppStyle != null) {
                            slidingUpWidgetsCellAppStyle.setDarkMode(launcher.isDarkMode);
                        }
                        jVar = launcher.mEditMenu;
                        if (jVar != null) {
                            jVar2 = launcher.mEditMenu;
                            jVar2.setDarkMode(launcher.isDarkMode);
                        }
                        if (!z5) {
                            view.postOnAnimation(this);
                            return;
                        }
                        return;
                    }
                } else if (!this.f17092m && (viewOnClickListenerC1988d = launcher.leftPage) != null) {
                    viewOnClickListenerC1988d.setDarkMode(launcher.isDarkMode);
                    view.postOnAnimation(this);
                    return;
                }
                if (!this.f17094o && (nVar = launcher.appsLibraryLayout) != null) {
                    nVar.setDarkMode(launcher.isDarkMode);
                    view.postOnAnimation(this);
                    return;
                }
                widgetsContainerView = launcher.mWidgetsView;
                if (widgetsContainerView != null) {
                }
                slidingUpWidgetsCellAppStyle = launcher.mWidgetsAppStyle;
                if (slidingUpWidgetsCellAppStyle != null) {
                }
                jVar = launcher.mEditMenu;
                if (jVar != null) {
                }
                if (!z5) {
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
