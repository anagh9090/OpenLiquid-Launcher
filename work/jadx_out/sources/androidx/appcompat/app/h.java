package androidx.appcompat.app;

import O.J;
import O.S;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;
import m.C1917h0;
import r.C2040f;

/* loaded from: classes.dex */
public class h extends Dialog implements DialogInterface, k {

    /* renamed from: k, reason: collision with root package name */
    public u f4913k;

    /* renamed from: l, reason: collision with root package name */
    public final v f4914l;

    /* renamed from: m, reason: collision with root package name */
    public final g f4915m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(ContextThemeWrapper contextThemeWrapper, int i6) {
        super(contextThemeWrapper, r2);
        int i7;
        int c6 = c(contextThemeWrapper, i6);
        if (c6 == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i7 = typedValue.resourceId;
        } else {
            i7 = c6;
        }
        this.f4914l = new v(this);
        l a6 = a();
        if (c6 == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            c6 = typedValue2.resourceId;
        }
        ((u) a6).f4974W = c6;
        a6.c();
        this.f4915m = new g(getContext(), this, getWindow());
    }

    public static int c(Context context, int i6) {
        if (((i6 >>> 24) & 255) >= 1) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final l a() {
        if (this.f4913k == null) {
            C2040f c2040f = l.f4920k;
            this.f4913k = new u(getContext(), getWindow(), this, this);
        }
        return this.f4913k;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        u uVar = (u) a();
        uVar.q();
        ((ViewGroup) uVar.f4955D.findViewById(android.R.id.content)).addView(view, layoutParams);
        uVar.f4988p.f4927k.onContentChanged();
    }

    public final void b(Bundle bundle) {
        u uVar = (u) a();
        LayoutInflater from = LayoutInflater.from(uVar.f4986n);
        if (from.getFactory() == null) {
            from.setFactory2(uVar);
        } else {
            boolean z5 = from.getFactory2() instanceof u;
        }
        super.onCreate(bundle);
        a().c();
    }

    public final void d(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().h(charSequence);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        a().d();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return e2.e.n(this.f4914l, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i6) {
        u uVar = (u) a();
        uVar.q();
        return uVar.f4987o.findViewById(i6);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        a().a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.view.View, android.view.ViewGroup] */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z5;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        ListAdapter listAdapter;
        ?? r14;
        int i8;
        int i9;
        ?? r22;
        View findViewById;
        b(bundle);
        g gVar = this.f4915m;
        gVar.f4891b.setContentView(gVar.f4906s);
        Window window = gVar.f4892c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view = gVar.f4894f;
        if (view == null) {
            view = null;
        }
        int i10 = 0;
        if (view != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 || !g.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z5) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            charSequence = null;
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (gVar.g) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (gVar.e != null) {
                ((LinearLayout.LayoutParams) ((C1917h0) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            charSequence = null;
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup c6 = g.c(findViewById6, findViewById3);
        ?? c7 = g.c(findViewById7, findViewById4);
        ViewGroup c8 = g.c(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        gVar.f4898k = nestedScrollView;
        nestedScrollView.setFocusable(false);
        gVar.f4898k.setNestedScrollingEnabled(false);
        TextView textView = (TextView) c7.findViewById(android.R.id.message);
        gVar.f4902o = textView;
        if (textView != null) {
            textView.setVisibility(8);
            gVar.f4898k.removeView(gVar.f4902o);
            if (gVar.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) gVar.f4898k.getParent();
                int indexOfChild = viewGroup2.indexOfChild(gVar.f4898k);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(gVar.e, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                c7.setVisibility(8);
            }
        }
        Button button = (Button) c8.findViewById(android.R.id.button1);
        gVar.f4895h = button;
        ViewOnClickListenerC0174a viewOnClickListenerC0174a = gVar.f4912y;
        button.setOnClickListener(viewOnClickListenerC0174a);
        if (TextUtils.isEmpty(charSequence)) {
            gVar.f4895h.setVisibility(8);
            charSequence2 = charSequence;
            i6 = 0;
        } else {
            charSequence2 = charSequence;
            gVar.f4895h.setText(charSequence2);
            gVar.f4895h.setVisibility(0);
            i6 = 1;
        }
        Button button2 = (Button) c8.findViewById(android.R.id.button2);
        gVar.f4896i = button2;
        button2.setOnClickListener(viewOnClickListenerC0174a);
        if (TextUtils.isEmpty(charSequence2)) {
            gVar.f4896i.setVisibility(8);
        } else {
            gVar.f4896i.setText(charSequence2);
            gVar.f4896i.setVisibility(0);
            i6 |= 2;
        }
        Button button3 = (Button) c8.findViewById(android.R.id.button3);
        gVar.f4897j = button3;
        button3.setOnClickListener(viewOnClickListenerC0174a);
        if (TextUtils.isEmpty(charSequence2)) {
            gVar.f4897j.setVisibility(8);
        } else {
            gVar.f4897j.setText(charSequence2);
            gVar.f4897j.setVisibility(0);
            i6 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        gVar.f4890a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i6 == 1) {
                Button button4 = gVar.f4895h;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i6 == 2) {
                Button button5 = gVar.f4896i;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i6 == 4) {
                Button button6 = gVar.f4897j;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i6 == 0) {
            c8.setVisibility(8);
        }
        if (gVar.f4903p != null) {
            c6.addView(gVar.f4903p, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            gVar.f4900m = (ImageView) window.findViewById(android.R.id.icon);
            if (!TextUtils.isEmpty(gVar.f4893d) && gVar.f4910w) {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                gVar.f4901n = textView2;
                textView2.setText(gVar.f4893d);
                Drawable drawable = gVar.f4899l;
                if (drawable != null) {
                    gVar.f4900m.setImageDrawable(drawable);
                } else {
                    gVar.f4901n.setPadding(gVar.f4900m.getPaddingLeft(), gVar.f4900m.getPaddingTop(), gVar.f4900m.getPaddingRight(), gVar.f4900m.getPaddingBottom());
                    gVar.f4900m.setVisibility(8);
                }
            } else {
                window.findViewById(R.id.title_template).setVisibility(8);
                gVar.f4900m.setVisibility(8);
                c6.setVisibility(8);
            }
        }
        if (viewGroup.getVisibility() != 8) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (c6 != null && c6.getVisibility() != 8) {
            i7 = 1;
        } else {
            i7 = 0;
        }
        if (c8.getVisibility() != 8) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!z7 && (findViewById = c7.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i7 != 0) {
            NestedScrollView nestedScrollView2 = gVar.f4898k;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            if (gVar.e != null) {
                r22 = c6.findViewById(R.id.titleDividerNoCustom);
            } else {
                r22 = charSequence2;
            }
            if (r22 != 0) {
                r22.setVisibility(0);
            }
        } else {
            View findViewById9 = c7.findViewById(R.id.textSpacerNoTitle);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = gVar.e;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.getClass();
            if (!z7 || i7 == 0) {
                int paddingLeft = alertController$RecycleListView.getPaddingLeft();
                if (i7 != 0) {
                    i8 = alertController$RecycleListView.getPaddingTop();
                } else {
                    i8 = alertController$RecycleListView.f4837k;
                }
                int paddingRight = alertController$RecycleListView.getPaddingRight();
                if (z7) {
                    i9 = alertController$RecycleListView.getPaddingBottom();
                } else {
                    i9 = alertController$RecycleListView.f4838l;
                }
                alertController$RecycleListView.setPadding(paddingLeft, i8, paddingRight, i9);
            }
        }
        if (!z6) {
            View view2 = gVar.e;
            if (view2 == null) {
                view2 = gVar.f4898k;
            }
            if (view2 != null) {
                if (z7) {
                    i10 = 2;
                }
                int i11 = i7 | i10;
                View findViewById10 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById11 = window.findViewById(R.id.scrollIndicatorDown);
                int i12 = Build.VERSION.SDK_INT;
                ?? r6 = findViewById10;
                if (i12 >= 23) {
                    WeakHashMap weakHashMap = S.f2213a;
                    if (i12 >= 23) {
                        J.b(view2, i11, 3);
                    }
                    if (findViewById10 != null) {
                        c7.removeView(findViewById10);
                    }
                    if (findViewById11 != null) {
                        c7.removeView(findViewById11);
                    }
                } else {
                    if (findViewById10 != null) {
                        r6 = findViewById10;
                        if ((i11 & 1) == 0) {
                            c7.removeView(findViewById10);
                            r6 = charSequence2;
                        }
                    }
                    if (findViewById11 != null && (i11 & 2) == 0) {
                        c7.removeView(findViewById11);
                        r14 = charSequence2;
                    } else {
                        r14 = findViewById11;
                    }
                    if (r6 != 0 || r14 != 0) {
                        AlertController$RecycleListView alertController$RecycleListView2 = gVar.e;
                        if (alertController$RecycleListView2 != null) {
                            alertController$RecycleListView2.setOnScrollListener(new C0175b(r6, r14));
                            gVar.e.post(new B3.g(gVar, r6, r14, 12));
                        } else {
                            if (r6 != 0) {
                                c7.removeView(r6);
                            }
                            if (r14 != 0) {
                                c7.removeView(r14);
                            }
                        }
                    }
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView3 = gVar.e;
        if (alertController$RecycleListView3 != null && (listAdapter = gVar.f4904q) != null) {
            alertController$RecycleListView3.setAdapter(listAdapter);
            int i13 = gVar.f4905r;
            if (i13 > -1) {
                alertController$RecycleListView3.setItemChecked(i13, true);
                alertController$RecycleListView3.setSelection(i13);
            }
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f4915m.f4898k;
        if (nestedScrollView != null && nestedScrollView.e(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f4915m.f4898k;
        if (nestedScrollView != null && nestedScrollView.e(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        u uVar = (u) a();
        uVar.v();
        C c6 = uVar.f4990r;
        if (c6 != null) {
            c6.f4849B = false;
            k.j jVar = c6.f4848A;
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    @Override // android.app.Dialog
    public final void setContentView(int i6) {
        a().g(i6);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i6) {
        super.setTitle(i6);
        a().h(getContext().getString(i6));
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        u uVar = (u) a();
        uVar.q();
        ViewGroup viewGroup = (ViewGroup) uVar.f4955D.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        uVar.f4988p.f4927k.onContentChanged();
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        d(charSequence);
        g gVar = this.f4915m;
        gVar.f4893d = charSequence;
        TextView textView = gVar.f4901n;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        u uVar = (u) a();
        uVar.q();
        ViewGroup viewGroup = (ViewGroup) uVar.f4955D.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        uVar.f4988p.f4927k.onContentChanged();
    }
}
