package com.luutinhit.launcher6;

import O.C0083p;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.Keep;
import com.luutinhit.launcher6.allapps.AllAppsRecyclerView;
import h3.C1787b;
import h3.RunnableC1786a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class BaseRecyclerViewFastScrollBar {

    /* renamed from: a, reason: collision with root package name */
    public AllAppsRecyclerView f16491a;

    /* renamed from: b, reason: collision with root package name */
    public BaseRecyclerViewFastScrollPopup f16492b;

    /* renamed from: c, reason: collision with root package name */
    public AnimatorSet f16493c;

    /* renamed from: d, reason: collision with root package name */
    public int f16494d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public Point f16495f;
    public Paint g;

    /* renamed from: h, reason: collision with root package name */
    public int f16496h;

    /* renamed from: i, reason: collision with root package name */
    public int f16497i;

    /* renamed from: j, reason: collision with root package name */
    public int f16498j;

    /* renamed from: k, reason: collision with root package name */
    public int f16499k;

    /* renamed from: l, reason: collision with root package name */
    public int f16500l;

    /* renamed from: m, reason: collision with root package name */
    public Path f16501m;

    /* renamed from: n, reason: collision with root package name */
    public Paint f16502n;

    /* renamed from: o, reason: collision with root package name */
    public int f16503o;

    /* renamed from: p, reason: collision with root package name */
    public float f16504p;

    /* renamed from: q, reason: collision with root package name */
    public int f16505q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16506r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f16507s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16508t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f16509u;

    /* renamed from: v, reason: collision with root package name */
    public int f16510v;

    /* renamed from: w, reason: collision with root package name */
    public Rect f16511w;

    /* renamed from: x, reason: collision with root package name */
    public Rect f16512x;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int, boolean] */
    public final void a(int i6, int i7, int i8, MotionEvent motionEvent) {
        ?? r10;
        boolean z5;
        float f6;
        String str;
        long j6;
        AllAppsRecyclerView allAppsRecyclerView = this.f16491a;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(allAppsRecyclerView.getContext());
        int action = motionEvent.getAction();
        int y5 = (int) motionEvent.getY();
        if (action != 0) {
            BaseRecyclerViewFastScrollPopup baseRecyclerViewFastScrollPopup = this.f16492b;
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        r10 = 0;
                    } else {
                        return;
                    }
                } else {
                    boolean z6 = this.f16509u;
                    int i9 = y5 - i7;
                    if (Math.abs(i9) > viewConfiguration.getScaledPagingTouchSlop()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z7 = z6 | z5;
                    this.f16509u = z7;
                    if (!this.f16506r && !z7) {
                        allAppsRecyclerView.f17604b1.getClass();
                        Point point = this.f16495f;
                        int i10 = point.x;
                        int i11 = point.y;
                        int i12 = this.f16498j + i10;
                        int i13 = this.f16499k + i11;
                        f6 = 0.0f;
                        Rect rect = this.f16512x;
                        rect.set(i10, i11, i12, i13);
                        int i14 = this.f16505q;
                        rect.inset(i14, i14);
                        if (rect.contains(i6, i8) && Math.abs(i9) > viewConfiguration.getScaledTouchSlop()) {
                            allAppsRecyclerView.getParent().requestDisallowInterceptTouchEvent(true);
                            this.f16506r = true;
                            if (this.f16508t) {
                                this.f16507s = true;
                            }
                            this.f16510v = (i8 - i7) + this.f16510v;
                            baseRecyclerViewFastScrollPopup.a(true);
                            c(true);
                        }
                    } else {
                        f6 = 0.0f;
                    }
                    if (this.f16506r) {
                        int i15 = allAppsRecyclerView.getBackgroundPadding().top;
                        float max = Math.max(i15, Math.min((allAppsRecyclerView.getHeight() - allAppsRecyclerView.getBackgroundPadding().bottom) - this.f16499k, y5 - this.f16510v));
                        float f7 = (max - i15) / (r2 - i15);
                        if (allAppsRecyclerView.f17604b1.f21683q == 0) {
                            str = "";
                        } else {
                            allAppsRecyclerView.w0();
                            ArrayList arrayList = allAppsRecyclerView.f17604b1.g;
                            h3.i iVar = (h3.i) arrayList.get(0);
                            int i16 = 1;
                            while (i16 < arrayList.size()) {
                                h3.i iVar2 = (h3.i) arrayList.get(i16);
                                if (iVar2.f21665c > f7) {
                                    break;
                                }
                                i16++;
                                iVar = iVar2;
                            }
                            C0083p c0083p = allAppsRecyclerView.f17606d1;
                            int y02 = (allAppsRecyclerView.y0(c0083p.f2280a) + allAppsRecyclerView.getPaddingTop()) - c0083p.f2281b;
                            int x02 = allAppsRecyclerView.x0(allAppsRecyclerView.f17604b1.f21683q);
                            C1787b c1787b = allAppsRecyclerView.f17605c1;
                            int i17 = c1787b.f21627c;
                            int i18 = iVar.f21664b.f21658a;
                            String str2 = iVar.f21663a;
                            if (i17 != i18) {
                                c1787b.f21627c = i18;
                                RunnableC1786a runnableC1786a = c1787b.f21633k;
                                AllAppsRecyclerView allAppsRecyclerView2 = c1787b.f21625a;
                                allAppsRecyclerView2.removeCallbacks(runnableC1786a);
                                RunnableC1786a runnableC1786a2 = c1787b.f21634l;
                                allAppsRecyclerView2.removeCallbacks(runnableC1786a2);
                                int childCount = allAppsRecyclerView2.getChildCount();
                                for (int i19 = 0; i19 < childCount; i19++) {
                                    KeyEvent.Callback childAt = allAppsRecyclerView2.getChildAt(i19);
                                    if (childAt instanceof InterfaceC1631o) {
                                        c1787b.f21630h.add((InterfaceC1631o) childAt);
                                    }
                                }
                                if (c1787b.f21629f) {
                                    c1787b.f21628d = str2;
                                    c1787b.e = null;
                                    c1787b.a();
                                } else {
                                    c1787b.f21628d = null;
                                    c1787b.e = str2;
                                    c1787b.f21629f = false;
                                    c1787b.a();
                                    if (c1787b.g) {
                                        j6 = 200;
                                    } else {
                                        j6 = 100;
                                    }
                                    allAppsRecyclerView2.postDelayed(runnableC1786a2, j6);
                                }
                                int min = Math.min(x02, allAppsRecyclerView2.y0(iVar.f21664b.f21662f) + allAppsRecyclerView2.getPaddingTop());
                                int[] iArr = c1787b.f21632j;
                                int length = iArr.length;
                                for (int i20 = 0; i20 < length; i20++) {
                                    iArr[i20] = (min - y02) / length;
                                }
                                c1787b.f21631i = 0;
                                allAppsRecyclerView2.postOnAnimation(runnableC1786a);
                            }
                            str = str2;
                        }
                        if (!str.equals(baseRecyclerViewFastScrollPopup.f16518h)) {
                            baseRecyclerViewFastScrollPopup.f16518h = str;
                            Paint paint = baseRecyclerViewFastScrollPopup.f16519i;
                            int length2 = str.length();
                            Rect rect2 = baseRecyclerViewFastScrollPopup.f16520j;
                            paint.getTextBounds(str, 0, length2, rect2);
                            rect2.right = (int) (paint.measureText(str) + rect2.left);
                        }
                        baseRecyclerViewFastScrollPopup.a(!str.isEmpty());
                        Rect rect3 = baseRecyclerViewFastScrollPopup.f16517f;
                        Rect rect4 = baseRecyclerViewFastScrollPopup.f16516d;
                        rect3.set(rect4);
                        if (baseRecyclerViewFastScrollPopup.f16521k > f6 && baseRecyclerViewFastScrollPopup.f16518h != null) {
                            AllAppsRecyclerView allAppsRecyclerView3 = baseRecyclerViewFastScrollPopup.f16514b;
                            int maxScrollbarWidth = allAppsRecyclerView3.getMaxScrollbarWidth();
                            Rect rect5 = baseRecyclerViewFastScrollPopup.f16520j;
                            int height = rect5.height();
                            int i21 = baseRecyclerViewFastScrollPopup.e;
                            int max2 = Math.max(i21, (((i21 - height) / 2) * 2) + rect5.width());
                            if (f3.z(baseRecyclerViewFastScrollPopup.f16513a)) {
                                int maxScrollbarWidth2 = (allAppsRecyclerView3.getMaxScrollbarWidth() * 2) + allAppsRecyclerView3.getBackgroundPadding().left;
                                rect4.left = maxScrollbarWidth2;
                                rect4.right = maxScrollbarWidth2 + max2;
                            } else {
                                int width = (allAppsRecyclerView3.getWidth() - allAppsRecyclerView3.getBackgroundPadding().right) - (allAppsRecyclerView3.getMaxScrollbarWidth() * 2);
                                rect4.right = width;
                                rect4.left = width - max2;
                            }
                            int i22 = i8 - ((int) (i21 * 1.5f));
                            rect4.top = i22;
                            int max3 = Math.max(maxScrollbarWidth, Math.min(i22, (allAppsRecyclerView3.getHeight() - maxScrollbarWidth) - i21));
                            rect4.top = max3;
                            rect4.bottom = max3 + i21;
                        } else {
                            rect4.setEmpty();
                        }
                        rect3.union(rect4);
                        allAppsRecyclerView.invalidate(rect3);
                        this.f16504p = max;
                        return;
                    }
                    return;
                }
            } else {
                r10 = 0;
            }
            this.f16510v = r10;
            this.f16504p = 0.0f;
            this.f16509u = r10;
            if (this.f16506r) {
                this.f16506r = r10;
                baseRecyclerViewFastScrollPopup.a(r10);
                c(r10);
                return;
            }
            return;
        }
        Point point2 = this.f16495f;
        int i23 = point2.x;
        int i24 = point2.y;
        int i25 = this.f16498j + i23;
        int i26 = this.f16499k + i24;
        Rect rect6 = this.f16512x;
        rect6.set(i23, i24, i25, i26);
        int i27 = this.f16505q;
        rect6.inset(i27, i27);
        if (rect6.contains(i6, i7)) {
            this.f16510v = i7 - this.f16495f.y;
        }
    }

    public final void b(int i6, int i7) {
        Point point = this.f16495f;
        int i8 = point.x;
        if (i8 == i6 && point.y == i7) {
            return;
        }
        int i9 = i8 - this.f16500l;
        int i10 = point.y;
        int i11 = i8 + this.f16498j;
        int i12 = this.f16499k;
        Rect rect = this.f16511w;
        rect.set(i9, i10, i11, i10 + i12);
        point.set(i6, i7);
        d();
        int i13 = point.x;
        int i14 = i13 - this.f16500l;
        int i15 = point.y;
        rect.union(i14, i15, i13 + this.f16498j, i12 + i15);
        this.f16491a.invalidate(rect);
    }

    public final void c(boolean z5) {
        int i6;
        int i7 = 1;
        AnimatorSet animatorSet = this.f16493c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f16493c = new AnimatorSet();
        int i8 = this.f16496h;
        int i9 = this.f16497i;
        if (z5) {
            i6 = i9;
        } else {
            i6 = i8;
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "trackWidth", i6);
        if (z5) {
            i8 = i9;
        }
        this.f16493c.playTogether(ofInt, ObjectAnimator.ofInt(this, "thumbWidth", i8));
        int i10 = this.f16494d;
        int i11 = this.e;
        if (i11 != i10) {
            ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            Integer valueOf = Integer.valueOf(this.g.getColor());
            if (z5) {
                i10 = i11;
            }
            ValueAnimator ofObject = ValueAnimator.ofObject(argbEvaluator, valueOf, Integer.valueOf(i10));
            ofObject.addUpdateListener(new C1566e(i7, this));
            this.f16493c.play(ofObject);
        }
        this.f16493c.setDuration(150L);
        this.f16493c.start();
    }

    public final void d() {
        this.f16500l = this.f16497i - this.f16498j;
        Path path = this.f16501m;
        path.reset();
        Point point = this.f16495f;
        path.moveTo(point.x + this.f16498j, point.y);
        float f6 = point.y;
        int i6 = this.f16499k;
        path.lineTo(point.x + this.f16498j, f6 + i6);
        path.lineTo(point.x, point.y + i6);
        int i7 = point.x;
        int i8 = point.y;
        path.cubicTo(i7, i8 + i6, i7 - this.f16500l, (i6 / 2.0f) + i8, i7, i8);
        path.close();
    }

    @Keep
    public int getThumbWidth() {
        return this.f16498j;
    }

    @Keep
    public int getTrackWidth() {
        return this.f16503o;
    }

    @Keep
    public void setThumbWidth(int i6) {
        Point point = this.f16495f;
        int i7 = point.x;
        int i8 = i7 - this.f16500l;
        int i9 = point.y;
        int i10 = i7 + this.f16498j;
        int i11 = this.f16499k;
        Rect rect = this.f16511w;
        rect.set(i8, i9, i10, i9 + i11);
        this.f16498j = i6;
        d();
        int i12 = point.x;
        int i13 = i12 - this.f16500l;
        int i14 = point.y;
        rect.union(i13, i14, i12 + this.f16498j, i11 + i14);
        this.f16491a.invalidate(rect);
    }

    @Keep
    public void setTrackWidth(int i6) {
        Point point = this.f16495f;
        int i7 = point.x;
        int i8 = i7 - this.f16500l;
        int i9 = i7 + this.f16498j;
        AllAppsRecyclerView allAppsRecyclerView = this.f16491a;
        int height = allAppsRecyclerView.getHeight();
        Rect rect = this.f16511w;
        rect.set(i8, 0, i9, height);
        this.f16503o = i6;
        d();
        int i10 = point.x;
        rect.union(i10 - this.f16500l, 0, i10 + this.f16498j, allAppsRecyclerView.getHeight());
        allAppsRecyclerView.invalidate(rect);
    }
}
