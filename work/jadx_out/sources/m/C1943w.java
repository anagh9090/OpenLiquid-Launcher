package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.google.android.renderscript.R;
import f.AbstractC1735a;

/* renamed from: m.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1943w extends CheckedTextView {

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.D f22651k;

    /* renamed from: l, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f22652l;

    /* renamed from: m, reason: collision with root package name */
    public final O f22653m;

    /* renamed from: n, reason: collision with root package name */
    public C1945y f22654n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0085 A[Catch: all -> 0x0064, TryCatch #1 {all -> 0x0064, blocks: (B:3:0x004b, B:5:0x0052, B:8:0x0058, B:9:0x007e, B:11:0x0085, B:12:0x008c, B:14:0x0093, B:21:0x0067, B:23:0x006d, B:25:0x0073), top: B:2:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0093 A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #1 {all -> 0x0064, blocks: (B:3:0x004b, B:5:0x0052, B:8:0x0058, B:9:0x007e, B:11:0x0085, B:12:0x008c, B:14:0x0093, B:21:0x0067, B:23:0x006d, B:25:0x0073), top: B:2:0x004b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1943w(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        F0.a(context);
        E0.a(getContext(), this);
        O o5 = new O(this);
        this.f22653m = o5;
        o5.d(attributeSet, R.attr.checkedTextViewStyle);
        o5.b();
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(this);
        this.f22652l = cVar;
        cVar.l(attributeSet, R.attr.checkedTextViewStyle);
        this.f22651k = new com.google.android.gms.ads.internal.util.D(this);
        Context context2 = getContext();
        int[] iArr = AbstractC1735a.f21338m;
        g2.e E5 = g2.e.E(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) E5.f21498m;
        O.S.o(this, getContext(), iArr, attributeSet, (TypedArray) E5.f21498m, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(c2.a.q(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(E5.s(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(AbstractC1905b0.d(typedArray.getInt(3, -1), null));
                }
                E5.G();
                getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(c2.a.q(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            E5.G();
            getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            E5.G();
            throw th;
        }
    }

    private C1945y getEmojiTextViewHelper() {
        if (this.f22654n == null) {
            this.f22654n = new C1945y(this);
        }
        return this.f22654n;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        O o5 = this.f22653m;
        if (o5 != null) {
            o5.b();
        }
        com.google.android.material.datepicker.c cVar = this.f22652l;
        if (cVar != null) {
            cVar.a();
        }
        com.google.android.gms.ads.internal.util.D d6 = this.f22651k;
        if (d6 != null) {
            d6.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return com.bumptech.glide.d.i0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f22652l;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f22652l;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        com.google.android.gms.ads.internal.util.D d6 = this.f22651k;
        if (d6 != null) {
            return (ColorStateList) d6.e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        com.google.android.gms.ads.internal.util.D d6 = this.f22651k;
        if (d6 != null) {
            return (PorterDuff.Mode) d6.f6963f;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        e2.e.E(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        com.google.android.material.datepicker.c cVar = this.f22652l;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f22652l;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        com.google.android.gms.ads.internal.util.D d6 = this.f22651k;
        if (d6 != null) {
            if (d6.f6961c) {
                d6.f6961c = false;
            } else {
                d6.f6961c = true;
                d6.b();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(com.bumptech.glide.d.j0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        com.google.android.material.datepicker.c cVar = this.f22652l;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f22652l;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        com.google.android.gms.ads.internal.util.D d6 = this.f22651k;
        if (d6 != null) {
            d6.e = colorStateList;
            d6.f6959a = true;
            d6.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        com.google.android.gms.ads.internal.util.D d6 = this.f22651k;
        if (d6 != null) {
            d6.f6963f = mode;
            d6.f6960b = true;
            d6.b();
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        O o5 = this.f22653m;
        if (o5 != null) {
            o5.e(context, i6);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i6) {
        setCheckMarkDrawable(c2.a.q(getContext(), i6));
    }
}
