package p1;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import q1.InterfaceC2024c;

/* renamed from: p1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2003a implements f {

    /* renamed from: k, reason: collision with root package name */
    public final ImageView f23418k;

    /* renamed from: l, reason: collision with root package name */
    public final g f23419l;

    /* renamed from: m, reason: collision with root package name */
    public Animatable f23420m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f23421n;

    public C2003a(ImageView imageView, int i6) {
        this.f23421n = i6;
        s1.f.c(imageView, "Argument must not be null");
        this.f23418k = imageView;
        this.f23419l = new g(imageView);
    }

    @Override // com.bumptech.glide.manager.k
    public final void a() {
        Animatable animatable = this.f23420m;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void b() {
        Animatable animatable = this.f23420m;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p1.f
    public final void c(o1.c cVar) {
        this.f23418k.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    @Override // p1.f
    public final void d(Drawable drawable) {
        k(null);
        this.f23420m = null;
        this.f23418k.setImageDrawable(drawable);
    }

    @Override // p1.f
    public final void e(Object obj, InterfaceC2024c interfaceC2024c) {
        if (interfaceC2024c != null && interfaceC2024c.a(obj, this)) {
            if (obj instanceof Animatable) {
                Animatable animatable = (Animatable) obj;
                this.f23420m = animatable;
                animatable.start();
                return;
            }
            this.f23420m = null;
            return;
        }
        k(obj);
        if (obj instanceof Animatable) {
            Animatable animatable2 = (Animatable) obj;
            this.f23420m = animatable2;
            animatable2.start();
            return;
        }
        this.f23420m = null;
    }

    @Override // p1.f
    public final void f(o1.f fVar) {
        int i6;
        g gVar = this.f23419l;
        ImageView imageView = gVar.f23432a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i7 = 0;
        if (layoutParams != null) {
            i6 = layoutParams.width;
        } else {
            i6 = 0;
        }
        int a6 = gVar.a(imageView.getWidth(), i6, paddingRight);
        ImageView imageView2 = gVar.f23432a;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        if (layoutParams2 != null) {
            i7 = layoutParams2.height;
        }
        int a7 = gVar.a(imageView2.getHeight(), i7, paddingBottom);
        if ((a6 <= 0 && a6 != Integer.MIN_VALUE) || (a7 <= 0 && a7 != Integer.MIN_VALUE)) {
            ArrayList arrayList = gVar.f23433b;
            if (!arrayList.contains(fVar)) {
                arrayList.add(fVar);
            }
            if (gVar.f23434c == null) {
                ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
                c cVar = new c(gVar);
                gVar.f23434c = cVar;
                viewTreeObserver.addOnPreDrawListener(cVar);
                return;
            }
            return;
        }
        fVar.l(a6, a7);
    }

    @Override // p1.f
    public final void g(o1.f fVar) {
        this.f23419l.f23433b.remove(fVar);
    }

    @Override // p1.f
    public final void h(Drawable drawable) {
        k(null);
        this.f23420m = null;
        this.f23418k.setImageDrawable(drawable);
    }

    @Override // p1.f
    public final o1.c i() {
        Object tag = this.f23418k.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof o1.c) {
                return (o1.c) tag;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // p1.f
    public final void j(Drawable drawable) {
        g gVar = this.f23419l;
        ViewTreeObserver viewTreeObserver = gVar.f23432a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(gVar.f23434c);
        }
        gVar.f23434c = null;
        gVar.f23433b.clear();
        Animatable animatable = this.f23420m;
        if (animatable != null) {
            animatable.stop();
        }
        k(null);
        this.f23420m = null;
        this.f23418k.setImageDrawable(drawable);
    }

    public final void k(Object obj) {
        switch (this.f23421n) {
            case 0:
                this.f23418k.setImageBitmap((Bitmap) obj);
                return;
            default:
                this.f23418k.setImageDrawable((Drawable) obj);
                return;
        }
    }

    public final String toString() {
        return "Target for: " + this.f23418k;
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
    }
}
