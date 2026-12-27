package B0;

import O.S;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class g extends o {

    /* renamed from: G, reason: collision with root package name */
    public static final String[] f227G = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: H, reason: collision with root package name */
    public static final C0002c f228H;

    /* renamed from: I, reason: collision with root package name */
    public static final C0002c f229I;

    /* renamed from: J, reason: collision with root package name */
    public static final C0002c f230J;

    /* renamed from: K, reason: collision with root package name */
    public static final C0002c f231K;

    /* renamed from: L, reason: collision with root package name */
    public static final C0002c f232L;

    static {
        new C0001b(PointF.class, "boundsOrigin").f218b = new Rect();
        f228H = new C0002c(0, PointF.class, "topLeft");
        f229I = new C0002c(1, PointF.class, "bottomRight");
        f230J = new C0002c(2, PointF.class, "bottomRight");
        f231K = new C0002c(3, PointF.class, "topLeft");
        f232L = new C0002c(4, PointF.class, "position");
    }

    public static void K(v vVar) {
        View view = vVar.f282b;
        WeakHashMap weakHashMap = S.f2213a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap hashMap = vVar.f281a;
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", vVar.f282b.getParent());
    }

    @Override // B0.o
    public final void d(v vVar) {
        K(vVar);
    }

    @Override // B0.o
    public final void h(v vVar) {
        K(vVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [B0.f, java.lang.Object] */
    @Override // B0.o
    public final Animator n(ViewGroup viewGroup, v vVar, v vVar2) {
        int i6;
        g gVar;
        ObjectAnimator ofObject;
        if (vVar != null && vVar2 != null) {
            HashMap hashMap = vVar.f281a;
            HashMap hashMap2 = vVar2.f281a;
            ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
            ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
            if (viewGroup2 != null && viewGroup3 != null) {
                Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
                Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
                int i7 = rect.left;
                int i8 = rect2.left;
                int i9 = rect.top;
                int i10 = rect2.top;
                int i11 = rect.right;
                int i12 = rect2.right;
                int i13 = rect.bottom;
                int i14 = rect2.bottom;
                int i15 = i11 - i7;
                int i16 = i13 - i9;
                int i17 = i12 - i8;
                int i18 = i14 - i10;
                Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
                Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
                if ((i15 != 0 && i16 != 0) || (i17 != 0 && i18 != 0)) {
                    if (i7 == i8 && i9 == i10) {
                        i6 = 0;
                    } else {
                        i6 = 1;
                    }
                    if (i11 != i12 || i13 != i14) {
                        i6++;
                    }
                } else {
                    i6 = 0;
                }
                if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                    i6++;
                }
                if (i6 > 0) {
                    View view = vVar2.f282b;
                    w.a(view, i7, i9, i11, i13);
                    if (i6 == 2) {
                        if (i15 == i17 && i16 == i18) {
                            gVar = this;
                            gVar.f254C.getClass();
                            ofObject = ObjectAnimator.ofObject(view, f232L, (TypeConverter) null, P2.e.j(i7, i9, i8, i10));
                        } else {
                            gVar = this;
                            ?? obj = new Object();
                            obj.e = view;
                            gVar.f254C.getClass();
                            ObjectAnimator ofObject2 = ObjectAnimator.ofObject(obj, f228H, (TypeConverter) null, P2.e.j(i7, i9, i8, i10));
                            gVar.f254C.getClass();
                            ObjectAnimator ofObject3 = ObjectAnimator.ofObject(obj, f229I, (TypeConverter) null, P2.e.j(i11, i13, i12, i14));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(ofObject2, ofObject3);
                            animatorSet.addListener(new C0003d(obj));
                            ofObject = animatorSet;
                        }
                    } else {
                        gVar = this;
                        if (i7 == i8 && i9 == i10) {
                            gVar.f254C.getClass();
                            ofObject = ObjectAnimator.ofObject(view, f230J, (TypeConverter) null, P2.e.j(i11, i13, i12, i14));
                        } else {
                            gVar.f254C.getClass();
                            ofObject = ObjectAnimator.ofObject(view, f231K, (TypeConverter) null, P2.e.j(i7, i9, i8, i10));
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                        com.bumptech.glide.d.g0(viewGroup4, true);
                        gVar.a(new C0004e(viewGroup4));
                    }
                    return ofObject;
                }
            }
        }
        return null;
    }

    @Override // B0.o
    public final String[] t() {
        return f227G;
    }
}
