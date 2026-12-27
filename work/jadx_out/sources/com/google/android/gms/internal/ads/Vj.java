package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class Vj implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10693k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Xj f10694l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f10695m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ WindowManager f10696n;

    public /* synthetic */ Vj(Xj xj, WindowManager windowManager, FrameLayout frameLayout) {
        this.f10694l = xj;
        this.f10696n = windowManager;
        this.f10695m = frameLayout;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [com.google.android.gms.internal.ads.Wj] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        int i6;
        switch (this.f10693k) {
            case 0:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                Xj xj = this.f10694l;
                xj.getClass();
                E1.k.d("Hide native ad policy validator overlay.");
                interfaceC0306Ie.L().setVisibility(8);
                if (interfaceC0306Ie.L().getWindowToken() != null) {
                    this.f10696n.removeView(interfaceC0306Ie.L());
                }
                interfaceC0306Ie.destroy();
                ViewTreeObserver viewTreeObserver = this.f10695m.getViewTreeObserver();
                if (xj.f10948c != null && viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(xj.f10948c);
                    return;
                }
                return;
            default:
                final InterfaceC0306Ie interfaceC0306Ie2 = (InterfaceC0306Ie) obj;
                Xj xj2 = this.f10694l;
                xj2.getClass();
                interfaceC0306Ie2.J().f10826q = new C1049oj(16, xj2, map);
                if (map != null) {
                    final FrameLayout frameLayout = this.f10695m;
                    Context context = frameLayout.getContext();
                    String str = (String) map.get("validator_width");
                    C1161r7 c1161r7 = AbstractC1293u7.j7;
                    B1.r rVar = B1.r.f441d;
                    int b2 = Xj.b(((Integer) rVar.f444c.a(c1161r7)).intValue(), context, str);
                    String str2 = (String) map.get("validator_height");
                    C1161r7 c1161r72 = AbstractC1293u7.k7;
                    SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                    int b6 = Xj.b(((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).intValue(), context, str2);
                    int b7 = Xj.b(0, context, (String) map.get("validator_x"));
                    int b8 = Xj.b(0, context, (String) map.get("validator_y"));
                    interfaceC0306Ie2.P0(new I2.F(1, b2, b6));
                    try {
                        interfaceC0306Ie2.m0().getSettings().setUseWideViewPort(((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.l7)).booleanValue());
                        interfaceC0306Ie2.m0().getSettings().setLoadWithOverviewMode(((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.m7)).booleanValue());
                    } catch (NullPointerException unused) {
                    }
                    final WindowManager.LayoutParams e02 = c2.a.e0();
                    e02.x = b7;
                    e02.y = b8;
                    View L5 = interfaceC0306Ie2.L();
                    final WindowManager windowManager = this.f10696n;
                    windowManager.updateViewLayout(L5, e02);
                    final String str3 = (String) map.get("orientation");
                    Rect rect = new Rect();
                    if (frameLayout.getGlobalVisibleRect(rect)) {
                        if (!"1".equals(str3) && !"2".equals(str3)) {
                            i6 = rect.top;
                        } else {
                            i6 = rect.bottom;
                        }
                        final int i7 = i6 - b8;
                        xj2.f10948c = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.gms.internal.ads.Wj
                            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                            public final void onScrollChanged() {
                                Rect rect2 = new Rect();
                                if (frameLayout.getGlobalVisibleRect(rect2)) {
                                    InterfaceC0306Ie interfaceC0306Ie3 = interfaceC0306Ie2;
                                    if (interfaceC0306Ie3.L().getWindowToken() != null) {
                                        String str4 = str3;
                                        boolean equals = "1".equals(str4);
                                        WindowManager.LayoutParams layoutParams = e02;
                                        int i8 = i7;
                                        if (!equals && !"2".equals(str4)) {
                                            layoutParams.y = rect2.top - i8;
                                        } else {
                                            layoutParams.y = rect2.bottom - i8;
                                        }
                                        windowManager.updateViewLayout(interfaceC0306Ie3.L(), layoutParams);
                                    }
                                }
                            }
                        };
                        ViewTreeObserver viewTreeObserver2 = frameLayout.getViewTreeObserver();
                        if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                            viewTreeObserver2.addOnScrollChangedListener(xj2.f10948c);
                        }
                    }
                    String str4 = (String) map.get("overlay_url");
                    if (!TextUtils.isEmpty(str4)) {
                        interfaceC0306Ie2.loadUrl(str4);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ Vj(Xj xj, FrameLayout frameLayout, WindowManager windowManager) {
        this.f10694l = xj;
        this.f10695m = frameLayout;
        this.f10696n = windowManager;
    }
}
