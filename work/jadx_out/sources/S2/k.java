package S2;

import D.v;
import I2.C;
import O.K;
import O.S;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import v2.C2169a;
import v2.C2170b;

/* loaded from: classes.dex */
public final class k extends LinearLayout {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f3073v = 0;

    /* renamed from: k, reason: collision with root package name */
    public h f3074k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f3075l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f3076m;

    /* renamed from: n, reason: collision with root package name */
    public View f3077n;

    /* renamed from: o, reason: collision with root package name */
    public C2169a f3078o;

    /* renamed from: p, reason: collision with root package name */
    public View f3079p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f3080q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f3081r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f3082s;

    /* renamed from: t, reason: collision with root package name */
    public int f3083t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ TabLayout f3084u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TabLayout tabLayout, Context context) {
        super(context);
        I0.j jVar;
        int i6 = 11;
        this.f3084u = tabLayout;
        this.f3083t = 2;
        f(context);
        int i7 = tabLayout.f16330n;
        WeakHashMap weakHashMap = S.f2213a;
        setPaddingRelative(i7, tabLayout.f16331o, tabLayout.f16332p, tabLayout.f16333q);
        setGravity(17);
        setOrientation(!tabLayout.f16310K ? 1 : 0);
        setClickable(true);
        Context context2 = getContext();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            jVar = new I0.j(i6, v.e(context2));
        } else {
            jVar = new I0.j(i6, (Object) null);
        }
        if (i8 >= 24) {
            K.a(this, B2.a.h((PointerIcon) jVar.f1536l));
        }
    }

    private C2169a getBadge() {
        return this.f3078o;
    }

    private C2169a getOrCreateBadge() {
        if (this.f3078o == null) {
            this.f3078o = new C2169a(getContext());
        }
        c();
        C2169a c2169a = this.f3078o;
        if (c2169a != null) {
            return c2169a;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    public final void a(View view) {
        FrameLayout frameLayout;
        if (this.f3078o != null && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            C2169a c2169a = this.f3078o;
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            c2169a.setBounds(rect);
            FrameLayout frameLayout2 = null;
            c2169a.e(view, null);
            WeakReference weakReference = c2169a.f24361w;
            if (weakReference != null) {
                frameLayout = (FrameLayout) weakReference.get();
            } else {
                frameLayout = null;
            }
            if (frameLayout != null) {
                WeakReference weakReference2 = c2169a.f24361w;
                if (weakReference2 != null) {
                    frameLayout2 = (FrameLayout) weakReference2.get();
                }
                frameLayout2.setForeground(c2169a);
            } else {
                view.getOverlay().add(c2169a);
            }
            this.f3077n = view;
        }
    }

    public final void b() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        if (this.f3078o != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f3077n;
            if (view != null) {
                C2169a c2169a = this.f3078o;
                if (c2169a != null) {
                    WeakReference weakReference = c2169a.f24361w;
                    if (weakReference != null) {
                        frameLayout = (FrameLayout) weakReference.get();
                    } else {
                        frameLayout = null;
                    }
                    if (frameLayout != null) {
                        WeakReference weakReference2 = c2169a.f24361w;
                        if (weakReference2 != null) {
                            frameLayout2 = (FrameLayout) weakReference2.get();
                        } else {
                            frameLayout2 = null;
                        }
                        frameLayout2.setForeground(null);
                    } else {
                        view.getOverlay().remove(c2169a);
                    }
                }
                this.f3077n = null;
            }
        }
    }

    public final void c() {
        h hVar;
        if (this.f3078o != null) {
            if (this.f3079p != null) {
                b();
                return;
            }
            ImageView imageView = this.f3076m;
            if (imageView != null && (hVar = this.f3074k) != null && hVar.f3063a != null) {
                if (this.f3077n != imageView) {
                    b();
                    a(this.f3076m);
                    return;
                } else {
                    d(imageView);
                    return;
                }
            }
            TextView textView = this.f3075l;
            if (textView != null && this.f3074k != null) {
                if (this.f3077n != textView) {
                    b();
                    a(this.f3075l);
                    return;
                } else {
                    d(textView);
                    return;
                }
            }
            b();
        }
    }

    public final void d(View view) {
        C2169a c2169a = this.f3078o;
        if (c2169a != null && view == this.f3077n) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            c2169a.setBounds(rect);
            c2169a.e(view, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z5;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3082s;
        if (drawable != null && drawable.isStateful()) {
            z5 = this.f3082s.setState(drawableState);
        } else {
            z5 = false;
        }
        if (z5) {
            invalidate();
            this.f3084u.invalidate();
        }
    }

    public final void e() {
        View view;
        h hVar = this.f3074k;
        if (hVar != null) {
            view = hVar.e;
        } else {
            view = null;
        }
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view);
                }
                addView(view);
            }
            this.f3079p = view;
            TextView textView = this.f3075l;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.f3076m;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.f3076m.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.f3080q = textView2;
            if (textView2 != null) {
                this.f3083t = textView2.getMaxLines();
            }
            this.f3081r = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view2 = this.f3079p;
            if (view2 != null) {
                removeView(view2);
                this.f3079p = null;
            }
            this.f3080q = null;
            this.f3081r = null;
        }
        boolean z5 = false;
        if (this.f3079p == null) {
            if (this.f3076m == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.google.android.renderscript.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                this.f3076m = imageView2;
                addView(imageView2, 0);
            }
            if (this.f3075l == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.google.android.renderscript.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                this.f3075l = textView3;
                addView(textView3);
                this.f3083t = this.f3075l.getMaxLines();
            }
            TextView textView4 = this.f3075l;
            TabLayout tabLayout = this.f3084u;
            com.bumptech.glide.d.S(textView4, tabLayout.f16334r);
            ColorStateList colorStateList = tabLayout.f16335s;
            if (colorStateList != null) {
                this.f3075l.setTextColor(colorStateList);
            }
            g(this.f3075l, this.f3076m);
            c();
            ImageView imageView3 = this.f3076m;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new j(this, imageView3));
            }
            TextView textView5 = this.f3075l;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new j(this, textView5));
            }
        } else {
            TextView textView6 = this.f3080q;
            if (textView6 != null || this.f3081r != null) {
                g(textView6, this.f3081r);
            }
        }
        if (hVar != null && !TextUtils.isEmpty(hVar.f3065c)) {
            setContentDescription(hVar.f3065c);
        }
        if (hVar != null) {
            TabLayout tabLayout2 = hVar.f3067f;
            if (tabLayout2 != null) {
                int selectedTabPosition = tabLayout2.getSelectedTabPosition();
                if (selectedTabPosition != -1 && selectedTabPosition == hVar.f3066d) {
                    z5 = true;
                }
            } else {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
        }
        setSelected(z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.graphics.drawable.RippleDrawable] */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, S2.k] */
    public final void f(Context context) {
        int i6;
        int i7 = 0;
        TabLayout tabLayout = this.f3084u;
        int i8 = tabLayout.f16300A;
        GradientDrawable gradientDrawable = null;
        if (i8 != 0) {
            Drawable q5 = c2.a.q(context, i8);
            this.f3082s = q5;
            if (q5 != null && q5.isStateful()) {
                this.f3082s.setState(getDrawableState());
            }
        } else {
            this.f3082s = null;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        if (tabLayout.f16337u != null) {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(1.0E-5f);
            gradientDrawable3.setColor(-1);
            ColorStateList colorStateList = tabLayout.f16337u;
            int[] iArr = N2.c.f2181b;
            if (colorStateList != null) {
                i6 = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            } else {
                i6 = 0;
            }
            int i9 = H.a.i(i6, Math.min(Color.alpha(i6) * 2, 255));
            int[][] iArr2 = {N2.c.f2182c, StateSet.NOTHING};
            int[] iArr3 = N2.c.f2180a;
            if (colorStateList != null) {
                i7 = colorStateList.getColorForState(iArr3, colorStateList.getDefaultColor());
            }
            ColorStateList colorStateList2 = new ColorStateList(iArr2, new int[]{i9, H.a.i(i7, Math.min(Color.alpha(i7) * 2, 255))});
            boolean z5 = tabLayout.f16314O;
            if (z5) {
                gradientDrawable2 = null;
            }
            if (!z5) {
                gradientDrawable = gradientDrawable3;
            }
            gradientDrawable2 = new RippleDrawable(colorStateList2, gradientDrawable2, gradientDrawable);
        }
        WeakHashMap weakHashMap = S.f2213a;
        setBackground(gradientDrawable2);
        tabLayout.invalidate();
    }

    public final void g(TextView textView, ImageView imageView) {
        Drawable drawable;
        CharSequence charSequence;
        int i6;
        Drawable drawable2;
        h hVar = this.f3074k;
        CharSequence charSequence2 = null;
        if (hVar != null && (drawable2 = hVar.f3063a) != null) {
            drawable = android.support.v4.media.session.i.R(drawable2).mutate();
        } else {
            drawable = null;
        }
        TabLayout tabLayout = this.f3084u;
        if (drawable != null) {
            drawable.setTintList(tabLayout.f16336t);
            PorterDuff.Mode mode = tabLayout.f16340x;
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        h hVar2 = this.f3074k;
        if (hVar2 != null) {
            charSequence = hVar2.f3064b;
        } else {
            charSequence = null;
        }
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (!isEmpty) {
                textView.setText(charSequence);
                this.f3074k.getClass();
                textView.setVisibility(0);
                setVisibility(0);
            } else {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            }
        }
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            if (!isEmpty && imageView.getVisibility() == 0) {
                i6 = (int) C.d(getContext(), 8);
            } else {
                i6 = 0;
            }
            if (tabLayout.f16310K) {
                if (i6 != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(i6);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (i6 != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = i6;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        h hVar3 = this.f3074k;
        if (hVar3 != null) {
            charSequence2 = hVar3.f3065c;
        }
        if (Build.VERSION.SDK_INT > 23) {
            if (isEmpty) {
                charSequence = charSequence2;
            }
            e5.b.P(this, charSequence);
        }
    }

    public int getContentHeight() {
        View[] viewArr = {this.f3075l, this.f3076m, this.f3079p};
        int i6 = 0;
        int i7 = 0;
        boolean z5 = false;
        for (int i8 = 0; i8 < 3; i8++) {
            View view = viewArr[i8];
            if (view != null && view.getVisibility() == 0) {
                if (z5) {
                    i7 = Math.min(i7, view.getTop());
                } else {
                    i7 = view.getTop();
                }
                if (z5) {
                    i6 = Math.max(i6, view.getBottom());
                } else {
                    i6 = view.getBottom();
                }
                z5 = true;
            }
        }
        return i6 - i7;
    }

    public int getContentWidth() {
        View[] viewArr = {this.f3075l, this.f3076m, this.f3079p};
        int i6 = 0;
        int i7 = 0;
        boolean z5 = false;
        for (int i8 = 0; i8 < 3; i8++) {
            View view = viewArr[i8];
            if (view != null && view.getVisibility() == 0) {
                if (z5) {
                    i7 = Math.min(i7, view.getLeft());
                } else {
                    i7 = view.getLeft();
                }
                if (z5) {
                    i6 = Math.max(i6, view.getRight());
                } else {
                    i6 = view.getRight();
                }
                z5 = true;
            }
        }
        return i6 - i7;
    }

    public h getTab() {
        return this.f3074k;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2169a c2169a = this.f3078o;
        if (c2169a != null && c2169a.isVisible()) {
            CharSequence contentDescription = getContentDescription();
            StringBuilder sb = new StringBuilder();
            sb.append((Object) contentDescription);
            sb.append(", ");
            C2169a c2169a2 = this.f3078o;
            Object obj = null;
            if (c2169a2.isVisible()) {
                boolean d6 = c2169a2.d();
                v2.c cVar = c2169a2.f24353o;
                if (d6) {
                    if (cVar.f24381b.f24372s != 0 && (context = (Context) c2169a2.f24349k.get()) != null) {
                        int c6 = c2169a2.c();
                        int i6 = c2169a2.f24356r;
                        C2170b c2170b = cVar.f24381b;
                        obj = c6 <= i6 ? context.getResources().getQuantityString(c2170b.f24372s, c2169a2.c(), Integer.valueOf(c2169a2.c())) : context.getString(c2170b.f24373t, Integer.valueOf(i6));
                    }
                } else {
                    obj = cVar.f24381b.f24371r;
                }
            }
            sb.append(obj);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) R0.f.z(0, 1, this.f3074k.f3066d, 1, false, isSelected()).f2873l);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) P.e.g.f2377a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.google.android.renderscript.R.string.item_view_role_description));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        TabLayout tabLayout = this.f3084u;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i6 = View.MeasureSpec.makeMeasureSpec(tabLayout.f16301B, Integer.MIN_VALUE);
        }
        super.onMeasure(i6, i7);
        if (this.f3075l != null) {
            float f6 = tabLayout.f16341y;
            int i8 = this.f3083t;
            ImageView imageView = this.f3076m;
            if (imageView != null && imageView.getVisibility() == 0) {
                i8 = 1;
            } else {
                TextView textView = this.f3075l;
                if (textView != null && textView.getLineCount() > 1) {
                    f6 = tabLayout.f16342z;
                }
            }
            float textSize = this.f3075l.getTextSize();
            int lineCount = this.f3075l.getLineCount();
            int maxLines = this.f3075l.getMaxLines();
            if (f6 != textSize || (maxLines >= 0 && i8 != maxLines)) {
                if (tabLayout.f16309J == 1 && f6 > textSize && lineCount == 1) {
                    Layout layout = this.f3075l.getLayout();
                    if (layout != null) {
                        if ((f6 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.f3075l.setTextSize(0, f6);
                this.f3075l.setMaxLines(i8);
                super.onMeasure(i6, i7);
            }
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean performClick = super.performClick();
        if (this.f3074k != null) {
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f3074k.a();
            return true;
        }
        return performClick;
    }

    @Override // android.view.View
    public void setSelected(boolean z5) {
        isSelected();
        super.setSelected(z5);
        TextView textView = this.f3075l;
        if (textView != null) {
            textView.setSelected(z5);
        }
        ImageView imageView = this.f3076m;
        if (imageView != null) {
            imageView.setSelected(z5);
        }
        View view = this.f3079p;
        if (view != null) {
            view.setSelected(z5);
        }
    }

    public void setTab(h hVar) {
        if (hVar != this.f3074k) {
            this.f3074k = hVar;
            e();
        }
    }
}
