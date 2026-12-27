package B0;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.renderscript.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class j extends o {

    /* renamed from: H, reason: collision with root package name */
    public static final String[] f238H = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: G, reason: collision with root package name */
    public final int f239G;

    public j(int i6) {
        this();
        this.f239G = i6;
    }

    public static void K(v vVar) {
        int visibility = vVar.f282b.getVisibility();
        HashMap hashMap = vVar.f281a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = vVar.f282b;
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, B0.D] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static D M(v vVar, v vVar2) {
        ?? obj = new Object();
        obj.f206a = false;
        obj.f207b = false;
        if (vVar != null) {
            HashMap hashMap = vVar.f281a;
            if (hashMap.containsKey("android:visibility:visibility")) {
                obj.f208c = ((Integer) hashMap.get("android:visibility:visibility")).intValue();
                obj.e = (ViewGroup) hashMap.get("android:visibility:parent");
                if (vVar2 != null) {
                    HashMap hashMap2 = vVar2.f281a;
                    if (hashMap2.containsKey("android:visibility:visibility")) {
                        obj.f209d = ((Integer) hashMap2.get("android:visibility:visibility")).intValue();
                        obj.f210f = (ViewGroup) hashMap2.get("android:visibility:parent");
                        if (vVar == null && vVar2 != null) {
                            int i6 = obj.f208c;
                            int i7 = obj.f209d;
                            if (i6 != i7 || obj.e != obj.f210f) {
                                if (i6 != i7) {
                                    if (i6 == 0) {
                                        obj.f207b = false;
                                        obj.f206a = true;
                                        return obj;
                                    }
                                    if (i7 == 0) {
                                        obj.f207b = true;
                                        obj.f206a = true;
                                        return obj;
                                    }
                                } else {
                                    if (obj.f210f == null) {
                                        obj.f207b = false;
                                        obj.f206a = true;
                                        return obj;
                                    }
                                    if (obj.e == null) {
                                        obj.f207b = true;
                                        obj.f206a = true;
                                        return obj;
                                    }
                                }
                            }
                        } else {
                            if (vVar != null && obj.f209d == 0) {
                                obj.f207b = true;
                                obj.f206a = true;
                                return obj;
                            }
                            if (vVar2 == null && obj.f208c == 0) {
                                obj.f207b = false;
                                obj.f206a = true;
                            }
                        }
                        return obj;
                    }
                }
                obj.f209d = -1;
                obj.f210f = null;
                if (vVar == null) {
                }
                if (vVar != null) {
                }
                if (vVar2 == null) {
                    obj.f207b = false;
                    obj.f206a = true;
                }
                return obj;
            }
        }
        obj.f208c = -1;
        obj.e = null;
        if (vVar2 != null) {
        }
        obj.f209d = -1;
        obj.f210f = null;
        if (vVar == null) {
        }
        if (vVar != null) {
        }
        if (vVar2 == null) {
        }
        return obj;
    }

    public final ObjectAnimator L(View view, float f6, float f7) {
        if (f6 == f7) {
            return null;
        }
        w.f284a.b0(view, f6);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, w.f285b, f7);
        ofFloat.addListener(new i(view));
        a(new h(0, view));
        return ofFloat;
    }

    @Override // B0.o
    public final void d(v vVar) {
        K(vVar);
    }

    @Override // B0.o
    public final void h(v vVar) {
        K(vVar);
        vVar.f281a.put("android:fade:transitionAlpha", Float.valueOf(w.f284a.a0(vVar.f282b)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if (M(r(r3, false), u(r3, false)).f206a != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0206  */
    @Override // B0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator n(ViewGroup viewGroup, v vVar, v vVar2) {
        View view;
        View view2;
        boolean z5;
        int i6;
        Object obj;
        View view3;
        Animator animator;
        char c6;
        char c7;
        View view4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        ViewGroup viewGroup2;
        int i7;
        int round;
        Bitmap bitmap;
        float f6;
        float f7;
        float f8;
        Float f9;
        int i8 = this.f239G;
        D M5 = M(vVar, vVar2);
        if (M5.f206a && (M5.e != null || M5.f210f != null)) {
            float f10 = 0.0f;
            boolean z10 = true;
            if (M5.f207b) {
                if ((i8 & 1) == 1 && vVar2 != null) {
                    View view5 = vVar2.f282b;
                    if (vVar == null) {
                        View view6 = (View) view5.getParent();
                    }
                    if (vVar != null && (f9 = (Float) vVar.f281a.get("android:fade:transitionAlpha")) != null) {
                        f8 = f9.floatValue();
                    } else {
                        f8 = 0.0f;
                    }
                    if (f8 != 1.0f) {
                        f10 = f8;
                    }
                    return L(view5, f10, 1.0f);
                }
            } else {
                int i9 = M5.f209d;
                if ((i8 & 2) == 2 && vVar != null) {
                    if (vVar2 != null) {
                        view = vVar2.f282b;
                    } else {
                        view = null;
                    }
                    View view7 = vVar.f282b;
                    View view8 = (View) view7.getTag(R.id.save_overlay_view);
                    if (view8 != null) {
                        i6 = i9;
                        obj = "android:fade:transitionAlpha";
                        view4 = null;
                        animator = null;
                        c6 = 0;
                        c7 = 1;
                    } else {
                        if (view != null && view.getParent() != null) {
                            if (i9 == 4 || view7 == view) {
                                view2 = view;
                                view = null;
                                z5 = false;
                            }
                            view = null;
                            view2 = null;
                            z5 = true;
                        } else {
                            if (view != null) {
                                view2 = null;
                                z5 = false;
                            }
                            view = null;
                            view2 = null;
                            z5 = true;
                        }
                        if (z5) {
                            if (view7.getParent() == null) {
                                i6 = i9;
                                obj = "android:fade:transitionAlpha";
                                view4 = view2;
                                z10 = false;
                                animator = null;
                                c6 = 0;
                                c7 = 1;
                                view8 = view7;
                            } else if (view7.getParent() instanceof View) {
                                View view9 = (View) view7.getParent();
                                animator = null;
                                c6 = 0;
                                if (!M(u(view9, true), r(view9, true)).f206a) {
                                    boolean z11 = u.f278a;
                                    Matrix matrix = new Matrix();
                                    matrix.setTranslate(-view9.getScrollX(), -view9.getScrollY());
                                    x xVar = w.f284a;
                                    xVar.c0(view7, matrix);
                                    xVar.d0(viewGroup, matrix);
                                    RectF rectF = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                    matrix.mapRect(rectF);
                                    int round2 = Math.round(rectF.left);
                                    int round3 = Math.round(rectF.top);
                                    c7 = 1;
                                    int round4 = Math.round(rectF.right);
                                    int round5 = Math.round(rectF.bottom);
                                    ImageView imageView = new ImageView(view7.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    if (u.f278a) {
                                        z6 = !view7.isAttachedToWindow();
                                        if (viewGroup != null) {
                                            z7 = viewGroup.isAttachedToWindow();
                                            z8 = u.f279b;
                                            if (!z8 && z6) {
                                                if (!z7) {
                                                    i6 = i9;
                                                    obj = "android:fade:transitionAlpha";
                                                    view3 = view2;
                                                    bitmap = null;
                                                    if (bitmap != null) {
                                                        imageView.setImageBitmap(bitmap);
                                                    }
                                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824), View.MeasureSpec.makeMeasureSpec(round5 - round3, 1073741824));
                                                    imageView.layout(round2, round3, round4, round5);
                                                    view8 = imageView;
                                                    view4 = view3;
                                                    z10 = false;
                                                } else {
                                                    viewGroup2 = (ViewGroup) view7.getParent();
                                                    int indexOfChild = viewGroup2.indexOfChild(view7);
                                                    z9 = z6;
                                                    viewGroup.getOverlay().add(view7);
                                                    i7 = indexOfChild;
                                                }
                                            } else {
                                                z9 = z6;
                                                viewGroup2 = null;
                                                i7 = 0;
                                            }
                                            view3 = view2;
                                            round = Math.round(rectF.width());
                                            i6 = i9;
                                            int round6 = Math.round(rectF.height());
                                            if (round > 0 || round6 <= 0) {
                                                obj = "android:fade:transitionAlpha";
                                                bitmap = null;
                                            } else {
                                                obj = "android:fade:transitionAlpha";
                                                float min = Math.min(1.0f, 1048576.0f / (round * round6));
                                                int round7 = Math.round(round * min);
                                                int round8 = Math.round(round6 * min);
                                                matrix.postTranslate(-rectF.left, -rectF.top);
                                                matrix.postScale(min, min);
                                                if (u.f280c) {
                                                    Picture picture = new Picture();
                                                    Canvas beginRecording = picture.beginRecording(round7, round8);
                                                    beginRecording.concat(matrix);
                                                    view7.draw(beginRecording);
                                                    picture.endRecording();
                                                    bitmap = Bitmap.createBitmap(picture);
                                                } else {
                                                    bitmap = Bitmap.createBitmap(round7, round8, Bitmap.Config.ARGB_8888);
                                                    Canvas canvas = new Canvas(bitmap);
                                                    canvas.concat(matrix);
                                                    view7.draw(canvas);
                                                }
                                            }
                                            if (z8 && z9) {
                                                viewGroup.getOverlay().remove(view7);
                                                viewGroup2.addView(view7, i7);
                                            }
                                            if (bitmap != null) {
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824), View.MeasureSpec.makeMeasureSpec(round5 - round3, 1073741824));
                                            imageView.layout(round2, round3, round4, round5);
                                            view8 = imageView;
                                            view4 = view3;
                                            z10 = false;
                                        }
                                    } else {
                                        z6 = false;
                                    }
                                    z7 = false;
                                    z8 = u.f279b;
                                    if (!z8) {
                                    }
                                    z9 = z6;
                                    viewGroup2 = null;
                                    i7 = 0;
                                    view3 = view2;
                                    round = Math.round(rectF.width());
                                    i6 = i9;
                                    int round62 = Math.round(rectF.height());
                                    if (round > 0) {
                                    }
                                    obj = "android:fade:transitionAlpha";
                                    bitmap = null;
                                    if (z8) {
                                        viewGroup.getOverlay().remove(view7);
                                        viewGroup2.addView(view7, i7);
                                    }
                                    if (bitmap != null) {
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824), View.MeasureSpec.makeMeasureSpec(round5 - round3, 1073741824));
                                    imageView.layout(round2, round3, round4, round5);
                                    view8 = imageView;
                                    view4 = view3;
                                    z10 = false;
                                } else {
                                    i6 = i9;
                                    obj = "android:fade:transitionAlpha";
                                    view3 = view2;
                                    c7 = 1;
                                    int id = view9.getId();
                                    if (view9.getParent() == null && id != -1) {
                                        viewGroup.findViewById(id);
                                    }
                                    view8 = view;
                                    view4 = view3;
                                    z10 = false;
                                }
                            }
                        }
                        i6 = i9;
                        obj = "android:fade:transitionAlpha";
                        view3 = view2;
                        animator = null;
                        c6 = 0;
                        c7 = 1;
                        view8 = view;
                        view4 = view3;
                        z10 = false;
                    }
                    HashMap hashMap = vVar.f281a;
                    if (view8 != null) {
                        if (!z10) {
                            int[] iArr = (int[]) hashMap.get("android:visibility:screenLocation");
                            int i10 = iArr[c6];
                            int i11 = iArr[c7];
                            int[] iArr2 = new int[2];
                            viewGroup.getLocationOnScreen(iArr2);
                            view8.offsetLeftAndRight((i10 - iArr2[c6]) - view8.getLeft());
                            view8.offsetTopAndBottom((i11 - iArr2[c7]) - view8.getTop());
                            viewGroup.getOverlay().add(view8);
                        }
                        w.f284a.getClass();
                        Float f11 = (Float) hashMap.get(obj);
                        if (f11 != null) {
                            f7 = f11.floatValue();
                        } else {
                            f7 = 1.0f;
                        }
                        ObjectAnimator L5 = L(view8, f7, 0.0f);
                        if (!z10) {
                            if (L5 == null) {
                                viewGroup.getOverlay().remove(view8);
                                return L5;
                            }
                            view7.setTag(R.id.save_overlay_view, view8);
                            a(new B(this, viewGroup, view8, view7));
                        }
                        return L5;
                    }
                    Object obj2 = obj;
                    if (view4 != null) {
                        int visibility = view4.getVisibility();
                        x xVar2 = w.f284a;
                        xVar2.T(0, view4);
                        xVar2.getClass();
                        Float f12 = (Float) hashMap.get(obj2);
                        if (f12 != null) {
                            f6 = f12.floatValue();
                        } else {
                            f6 = 1.0f;
                        }
                        ObjectAnimator L6 = L(view4, f6, 0.0f);
                        if (L6 != null) {
                            C c8 = new C(i6, view4);
                            L6.addListener(c8);
                            L6.addPauseListener(c8);
                            a(c8);
                            return L6;
                        }
                        xVar2.T(visibility, view4);
                        return L6;
                    }
                    return animator;
                }
            }
        }
        return null;
    }

    @Override // B0.o
    public final String[] t() {
        return f238H;
    }

    @Override // B0.o
    public final boolean v(v vVar, v vVar2) {
        if (vVar != null || vVar2 != null) {
            if (vVar == null || vVar2 == null || vVar2.f281a.containsKey("android:visibility:visibility") == vVar.f281a.containsKey("android:visibility:visibility")) {
                D M5 = M(vVar, vVar2);
                if (M5.f206a) {
                    if (M5.f208c == 0 || M5.f209d == 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public j() {
        this.f239G = 3;
    }
}
