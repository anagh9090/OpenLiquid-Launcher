package D1;

import B1.A0;
import O.S;
import T4.C0128i;
import W1.w;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.Xs;
import f.AbstractC1735a;
import m.AbstractC1905b0;
import m.C1944x;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f860a;

    /* renamed from: b, reason: collision with root package name */
    public int f861b;

    /* renamed from: c, reason: collision with root package name */
    public Object f862c;

    /* renamed from: d, reason: collision with root package name */
    public Object f863d;
    public Object e;

    public g() {
        this.f860a = 2;
        this.f862c = null;
        this.f863d = null;
        this.f861b = 0;
        this.e = new Object();
    }

    public void a() {
        ImageView imageView = (ImageView) this.f862c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC1905b0.b(drawable);
        }
        if (drawable != null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 <= 21 && i6 == 21) {
                if (((C0128i) this.e) == null) {
                    this.e = new Object();
                }
                C0128i c0128i = (C0128i) this.e;
                c0128i.f3415c = null;
                c0128i.f3414b = false;
                c0128i.f3416d = null;
                c0128i.f3413a = false;
                ColorStateList imageTintList = imageView.getImageTintList();
                if (imageTintList != null) {
                    c0128i.f3414b = true;
                    c0128i.f3415c = imageTintList;
                }
                PorterDuff.Mode imageTintMode = imageView.getImageTintMode();
                if (imageTintMode != null) {
                    c0128i.f3413a = true;
                    c0128i.f3416d = imageTintMode;
                }
                if (c0128i.f3414b || c0128i.f3413a) {
                    C1944x.e(drawable, c0128i, imageView.getDrawableState());
                    return;
                }
            }
            C0128i c0128i2 = (C0128i) this.f863d;
            if (c0128i2 != null) {
                C1944x.e(drawable, c0128i2, imageView.getDrawableState());
            }
        }
    }

    public void b(AttributeSet attributeSet, int i6) {
        int resourceId;
        ImageView imageView = (ImageView) this.f862c;
        Context context = imageView.getContext();
        int[] iArr = AbstractC1735a.g;
        g2.e E5 = g2.e.E(context, attributeSet, iArr, i6);
        S.o(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) E5.f21498m, i6);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) E5.f21498m;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = c2.a.q(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC1905b0.b(drawable);
            }
            if (typedArray.hasValue(2)) {
                android.support.v4.media.session.i.H(imageView, E5.s(2));
            }
            if (typedArray.hasValue(3)) {
                android.support.v4.media.session.i.I(imageView, AbstractC1905b0.d(typedArray.getInt(3, -1), null));
            }
            E5.G();
        } catch (Throwable th) {
            E5.G();
            throw th;
        }
    }

    public void c(int i6) {
        ImageView imageView = (ImageView) this.f862c;
        if (i6 != 0) {
            Drawable q5 = c2.a.q(imageView.getContext(), i6);
            if (q5 != null) {
                AbstractC1905b0.b(q5);
            }
            imageView.setImageDrawable(q5);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }

    public A0 d() {
        A0 a02;
        g gVar = (g) this.e;
        if (gVar == null) {
            a02 = null;
        } else {
            a02 = new A0(gVar.f861b, (String) gVar.f862c, (String) gVar.f863d, null, null);
        }
        return new A0(this.f861b, (String) this.f862c, (String) this.f863d, a02, null);
    }

    public Looper e() {
        Looper looper;
        synchronized (this.e) {
            try {
                if (this.f861b == 0) {
                    if (((HandlerThread) this.f862c) == null) {
                        E.k("Starting the looper thread.");
                        HandlerThread handlerThread = new HandlerThread("LooperProvider");
                        this.f862c = handlerThread;
                        handlerThread.start();
                        this.f863d = new Xs(((HandlerThread) this.f862c).getLooper(), 0);
                        E.k("Looper thread started.");
                    } else {
                        E.k("Resuming the looper thread");
                        this.e.notifyAll();
                    }
                } else {
                    w.f((HandlerThread) this.f862c, "Invalid state: handlerThread should already been initialized.");
                }
                this.f861b++;
                looper = ((HandlerThread) this.f862c).getLooper();
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.f861b);
        jSONObject.put("Message", (String) this.f862c);
        jSONObject.put("Domain", (String) this.f863d);
        g gVar = (g) this.e;
        if (gVar == null) {
            jSONObject.put("Cause", "null");
            return jSONObject;
        }
        jSONObject.put("Cause", gVar.f());
        return jSONObject;
    }

    public String toString() {
        switch (this.f860a) {
            case 4:
                try {
                    return f().toString(2);
                } catch (JSONException unused) {
                    return "Error forming toString output.";
                }
            default:
                return super.toString();
        }
    }

    public /* synthetic */ g(int i6) {
        this.f860a = i6;
    }

    public g(int i6, String str, String str2, g gVar) {
        this.f860a = 4;
        this.f861b = i6;
        this.f862c = str;
        this.f863d = str2;
        this.e = gVar;
    }

    public g(InterfaceC0306Ie interfaceC0306Ie) {
        this.f860a = 0;
        this.f862c = interfaceC0306Ie.getLayoutParams();
        ViewParent parent = interfaceC0306Ie.getParent();
        this.e = interfaceC0306Ie.h0();
        if (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            this.f863d = viewGroup;
            this.f861b = viewGroup.indexOfChild(interfaceC0306Ie.L());
            viewGroup.removeView(interfaceC0306Ie.L());
            interfaceC0306Ie.o0(true);
            return;
        }
        throw new Exception("Could not get the parent of the WebView for an overlay.");
    }

    public g(ImageView imageView) {
        this.f860a = 3;
        this.f861b = 0;
        this.f862c = imageView;
    }
}
