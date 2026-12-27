package com.luutinhit.launcher6;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Advanceable;
import android.widget.FrameLayout;
import java.util.ArrayList;
import s3.C2117f;

/* renamed from: com.luutinhit.launcher6.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1562d implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17966k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f17967l;

    public /* synthetic */ RunnableC1562d(int i6, Object obj) {
        this.f17966k = i6;
        this.f17967l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17966k) {
            case 0:
                ((ViewOnKeyListenerC1570f) this.f17967l).c(true);
                return;
            case 1:
                ((AbstractC1623m) this.f17967l).a();
                return;
            case 2:
                ((BubbleTextView) this.f17967l).f16593o1.start();
                return;
            case 3:
                V1.l lVar = (V1.l) this.f17967l;
                if (((FrameLayout) lVar.f3712d).getParent() != null && ((FrameLayout) lVar.f3712d).hasWindowFocus() && !lVar.f3710b && ((FrameLayout) lVar.f3712d).performLongClick()) {
                    ((FrameLayout) lVar.f3712d).setPressed(false);
                    lVar.f3710b = true;
                    return;
                }
                return;
            case 4:
                ((C1632o0) this.f17967l).f19040s.start();
                return;
            case 5:
                B3.g gVar = (B3.g) this.f17967l;
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) gVar.f558l;
                BubbleTextView bubbleTextView = (BubbleTextView) gVar.f559m;
                if (bubbleTextView.getTag() == abstractC1584i1) {
                    EnumC1655u0 enumC1655u0 = EnumC1655u0.NORMAL;
                    Drawable drawable = bubbleTextView.f16573Q0;
                    if (drawable instanceof FastBitmapDrawable) {
                        enumC1655u0 = ((FastBitmapDrawable) drawable).f16799d;
                    }
                    bubbleTextView.f16591l1 = null;
                    bubbleTextView.f16584c1 = true;
                    if (abstractC1584i1 instanceof C1558c) {
                        bubbleTextView.k0((C1558c) abstractC1584i1);
                    } else if (abstractC1584i1 instanceof W2) {
                        bubbleTextView.m0((W2) abstractC1584i1, T1.b().f17366b, false);
                        if (abstractC1584i1.f18367u < 9 && abstractC1584i1.f18359m >= 0) {
                            Workspace workspace = bubbleTextView.f16572P0.getWorkspace();
                            long j6 = abstractC1584i1.f18359m;
                            workspace.getClass();
                            View Q02 = workspace.Q0(new com.google.android.gms.internal.ads.J(j6));
                            if (Q02 != null) {
                                Q02.invalidate();
                            }
                        }
                    } else if (abstractC1584i1 instanceof C2117f) {
                        bubbleTextView.l0((C2117f) abstractC1584i1);
                    }
                    Drawable drawable2 = bubbleTextView.f16573Q0;
                    if (drawable2 instanceof FastBitmapDrawable) {
                        ((FastBitmapDrawable) drawable2).i(enumC1655u0);
                    }
                    bubbleTextView.f16584c1 = false;
                    return;
                }
                return;
            case 6:
                ((Advanceable) ((View) this.f17967l)).advance();
                return;
            case 7:
                ((RunnableC1573f2) this.f17967l).f18249l.b(false);
                return;
            case 8:
                RunnableC1593k2 runnableC1593k2 = (RunnableC1593k2) this.f17967l;
                InterfaceC1597l2 m5 = runnableC1593k2.f18422n.m();
                InterfaceC1597l2 interfaceC1597l2 = runnableC1593k2.f18420l;
                if (interfaceC1597l2 == m5 && m5 != null) {
                    interfaceC1597l2.bindAppsAdded(null, null, null, runnableC1593k2.f18421m);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = (ArrayList) this.f17967l;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((AbstractC1584i1) obj).e();
                }
                return;
            case 10:
                Launcher launcher = ((C1661v2) this.f17967l).f19343o;
                if (launcher != null) {
                    launcher.onAppWidgetHostReset();
                    return;
                }
                return;
            default:
                ((O2) this.f17967l).X();
                return;
        }
    }
}
