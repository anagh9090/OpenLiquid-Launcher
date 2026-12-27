package androidx.appcompat.widget;

import D1.g;
import T4.C0128i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.renderscript.R;
import m.E0;
import m.F0;

/* loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton {

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f5126k;

    /* renamed from: l, reason: collision with root package name */
    public final g f5127l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5128m;

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.datepicker.c cVar = this.f5126k;
        if (cVar != null) {
            cVar.a();
        }
        g gVar = this.f5127l;
        if (gVar != null) {
            gVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f5126k;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f5126k;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0128i c0128i;
        g gVar = this.f5127l;
        if (gVar == null || (c0128i = (C0128i) gVar.f863d) == null) {
            return null;
        }
        return (ColorStateList) c0128i.f3415c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0128i c0128i;
        g gVar = this.f5127l;
        if (gVar == null || (c0128i = (C0128i) gVar.f863d) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0128i.f3416d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        if (!(((ImageView) this.f5127l.f862c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        com.google.android.material.datepicker.c cVar = this.f5126k;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f5126k;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        g gVar = this.f5127l;
        if (gVar != null) {
            gVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        g gVar = this.f5127l;
        if (gVar != null && drawable != null && !this.f5128m) {
            gVar.f861b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (gVar != null) {
            gVar.a();
            if (!this.f5128m) {
                ImageView imageView = (ImageView) gVar.f862c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(gVar.f861b);
                }
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i6) {
        super.setImageLevel(i6);
        this.f5128m = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i6) {
        this.f5127l.c(i6);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        g gVar = this.f5127l;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        com.google.android.material.datepicker.c cVar = this.f5126k;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f5126k;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        g gVar = this.f5127l;
        if (gVar != null) {
            if (((C0128i) gVar.f863d) == null) {
                gVar.f863d = new Object();
            }
            C0128i c0128i = (C0128i) gVar.f863d;
            c0128i.f3415c = colorStateList;
            c0128i.f3414b = true;
            gVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        g gVar = this.f5127l;
        if (gVar != null) {
            if (((C0128i) gVar.f863d) == null) {
                gVar.f863d = new Object();
            }
            C0128i c0128i = (C0128i) gVar.f863d;
            c0128i.f3416d = mode;
            c0128i.f3413a = true;
            gVar.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        F0.a(context);
        this.f5128m = false;
        E0.a(getContext(), this);
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(this);
        this.f5126k = cVar;
        cVar.l(attributeSet, i6);
        g gVar = new g(this);
        this.f5127l = gVar;
        gVar.b(attributeSet, i6);
    }
}
