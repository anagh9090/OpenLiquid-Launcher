package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import e5.b;
import f.AbstractC1735a;
import l.AbstractC1876c;
import l.C1875b;
import l.InterfaceC1883j;
import l.MenuC1884k;
import l.m;
import l.x;
import m.InterfaceC1924l;
import m.P;

/* loaded from: classes.dex */
public class ActionMenuItemView extends P implements x, View.OnClickListener, InterfaceC1924l {

    /* renamed from: A, reason: collision with root package name */
    public final int f5016A;

    /* renamed from: q, reason: collision with root package name */
    public m f5017q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f5018r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f5019s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1883j f5020t;

    /* renamed from: u, reason: collision with root package name */
    public C1875b f5021u;

    /* renamed from: v, reason: collision with root package name */
    public AbstractC1876c f5022v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5023w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5024x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5025y;

    /* renamed from: z, reason: collision with root package name */
    public int f5026z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f5023w = h();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1735a.f21330c, 0, 0);
        this.f5025y = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f5016A = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f5026z = -1;
        setSaveEnabled(false);
    }

    @Override // m.InterfaceC1924l
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // l.x
    public final void e(m mVar) {
        int i6;
        this.f5017q = mVar;
        setIcon(mVar.getIcon());
        setTitle(mVar.getTitleCondensed());
        setId(mVar.f22221k);
        if (mVar.isVisible()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        setEnabled(mVar.isEnabled());
        if (mVar.hasSubMenu() && this.f5021u == null) {
            this.f5021u = new C1875b(this);
        }
    }

    @Override // m.InterfaceC1924l
    public final boolean f() {
        if (!TextUtils.isEmpty(getText()) && this.f5017q.getIcon() == null) {
            return true;
        }
        return false;
    }

    @Override // l.x
    public m getItemData() {
        return this.f5017q;
    }

    public final boolean h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (i6 < 480) {
            if ((i6 < 640 || i7 < 480) && configuration.orientation != 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void j() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z5 = true;
        boolean z6 = !TextUtils.isEmpty(this.f5018r);
        if (this.f5019s != null && ((this.f5017q.f22216I & 4) != 4 || (!this.f5023w && !this.f5024x))) {
            z5 = false;
        }
        boolean z7 = z6 & z5;
        CharSequence charSequence3 = null;
        if (z7) {
            charSequence = this.f5018r;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence charSequence4 = this.f5017q.f22208A;
        if (TextUtils.isEmpty(charSequence4)) {
            if (z7) {
                charSequence2 = null;
            } else {
                charSequence2 = this.f5017q.f22225o;
            }
            setContentDescription(charSequence2);
        } else {
            setContentDescription(charSequence4);
        }
        CharSequence charSequence5 = this.f5017q.f22209B;
        if (TextUtils.isEmpty(charSequence5)) {
            if (!z7) {
                charSequence3 = this.f5017q.f22225o;
            }
            b.P(this, charSequence3);
            return;
        }
        b.P(this, charSequence5);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC1883j interfaceC1883j = this.f5020t;
        if (interfaceC1883j != null) {
            interfaceC1883j.b(this.f5017q);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f5023w = h();
        j();
    }

    @Override // m.P, android.widget.TextView, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i9 = this.f5026z) >= 0) {
            super.setPadding(i9, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int measuredWidth = getMeasuredWidth();
        int i10 = this.f5025y;
        if (mode == Integer.MIN_VALUE) {
            i8 = Math.min(size, i10);
        } else {
            i8 = i10;
        }
        if (mode != 1073741824 && i10 > 0 && measuredWidth < i8) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
        }
        if (isEmpty && this.f5019s != null) {
            super.setPadding((getMeasuredWidth() - this.f5019s.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1875b c1875b;
        if (this.f5017q.hasSubMenu() && (c1875b = this.f5021u) != null && c1875b.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z5) {
    }

    public void setChecked(boolean z5) {
    }

    public void setExpandedFormat(boolean z5) {
        if (this.f5024x != z5) {
            this.f5024x = z5;
            m mVar = this.f5017q;
            if (mVar != null) {
                MenuC1884k menuC1884k = mVar.f22234x;
                menuC1884k.f22199u = true;
                menuC1884k.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f5019s = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = this.f5016A;
            if (intrinsicWidth > i6) {
                intrinsicHeight = (int) (intrinsicHeight * (i6 / intrinsicWidth));
                intrinsicWidth = i6;
            }
            if (intrinsicHeight > i6) {
                intrinsicWidth = (int) (intrinsicWidth * (i6 / intrinsicHeight));
            } else {
                i6 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i6);
        }
        setCompoundDrawables(drawable, null, null, null);
        j();
    }

    public void setItemInvoker(InterfaceC1883j interfaceC1883j) {
        this.f5020t = interfaceC1883j;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i6, int i7, int i8, int i9) {
        this.f5026z = i6;
        super.setPadding(i6, i7, i8, i9);
    }

    public void setPopupCallback(AbstractC1876c abstractC1876c) {
        this.f5022v = abstractC1876c;
    }

    public void setTitle(CharSequence charSequence) {
        this.f5018r = charSequence;
        j();
    }
}
