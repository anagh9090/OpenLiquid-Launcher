package h3;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.EnumC1655u0;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.InterfaceC1631o;
import com.luutinhit.launcher6.allapps.AllAppsRecyclerView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import r0.e0;

/* renamed from: h3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1787b {

    /* renamed from: a, reason: collision with root package name */
    public final AllAppsRecyclerView f21625a;

    /* renamed from: b, reason: collision with root package name */
    public final l f21626b;

    /* renamed from: d, reason: collision with root package name */
    public String f21628d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21629f;
    public boolean g;

    /* renamed from: i, reason: collision with root package name */
    public int f21631i;

    /* renamed from: c, reason: collision with root package name */
    public int f21627c = -1;

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f21630h = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    public final int[] f21632j = new int[10];

    /* renamed from: k, reason: collision with root package name */
    public final RunnableC1786a f21633k = new RunnableC1786a(this, 0);

    /* renamed from: l, reason: collision with root package name */
    public final RunnableC1786a f21634l = new RunnableC1786a(this, 1);

    public C1787b(AllAppsRecyclerView allAppsRecyclerView, l lVar) {
        this.f21625a = allAppsRecyclerView;
        this.f21626b = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i6;
        Iterator it = this.f21630h.iterator();
        while (it.hasNext()) {
            InterfaceC1631o interfaceC1631o = (InterfaceC1631o) it.next();
            e0 R5 = this.f21625a.R((View) interfaceC1631o);
            if (R5 != null) {
                i6 = R5.q();
            } else {
                i6 = -1;
            }
            b(interfaceC1631o, i6, true);
        }
    }

    public final void b(InterfaceC1631o interfaceC1631o, int i6, boolean z5) {
        EnumC1655u0 enumC1655u0;
        int i7;
        EnumC1655u0 enumC1655u02 = EnumC1655u0.NORMAL;
        if (this.f21628d != null && i6 > -1) {
            C1793h c1793h = (C1793h) this.f21626b.e.get(i6);
            if (c1793h.f21661d.equals(this.f21628d) && c1793h.f21658a == this.f21627c) {
                enumC1655u0 = EnumC1655u0.FAST_SCROLL_HIGHLIGHTED;
            } else {
                enumC1655u0 = EnumC1655u0.FAST_SCROLL_UNHIGHLIGHTED;
            }
        } else {
            enumC1655u0 = enumC1655u02;
        }
        BubbleTextView bubbleTextView = (BubbleTextView) interfaceC1631o;
        Drawable drawable = bubbleTextView.f16573Q0;
        if (drawable instanceof FastBitmapDrawable) {
            FastBitmapDrawable fastBitmapDrawable = (FastBitmapDrawable) drawable;
            if (z5) {
                EnumC1655u0 enumC1655u03 = fastBitmapDrawable.f16799d;
                if (fastBitmapDrawable.a(enumC1655u0)) {
                    ViewPropertyAnimator withLayer = bubbleTextView.animate().withLayer();
                    enumC1655u0.getClass();
                    ViewPropertyAnimator scaleY = withLayer.scaleX(1.0f).scaleY(1.0f);
                    if (enumC1655u0 == enumC1655u02) {
                        Objects.requireNonNull(enumC1655u03);
                        if (enumC1655u03 == EnumC1655u0.FAST_SCROLL_HIGHLIGHTED) {
                            i7 = 68;
                            scaleY.setStartDelay(i7).setDuration(FastBitmapDrawable.d(enumC1655u03, enumC1655u0)).start();
                            return;
                        }
                    }
                    i7 = 0;
                    scaleY.setStartDelay(i7).setDuration(FastBitmapDrawable.d(enumC1655u03, enumC1655u0)).start();
                    return;
                }
                return;
            }
            if (fastBitmapDrawable.i(enumC1655u0)) {
                bubbleTextView.animate().cancel();
                enumC1655u0.getClass();
                bubbleTextView.setScaleX(1.0f);
                bubbleTextView.setScaleY(1.0f);
            }
        }
    }
}
