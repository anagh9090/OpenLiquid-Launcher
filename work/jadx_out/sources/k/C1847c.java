package k;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.google.android.renderscript.R;

/* renamed from: k.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1847c extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public int f21897a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f21898b;

    /* renamed from: c, reason: collision with root package name */
    public LayoutInflater f21899c;

    /* renamed from: d, reason: collision with root package name */
    public Configuration f21900d;
    public Resources e;

    public C1847c(Context context, int i6) {
        super(context);
        this.f21897a = i6;
    }

    public final void a(Configuration configuration) {
        if (this.e == null) {
            if (this.f21900d == null) {
                this.f21900d = new Configuration(configuration);
                return;
            }
            throw new IllegalStateException("Override configuration has already been set");
        }
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f21898b == null) {
            this.f21898b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f21898b.setTo(theme);
            }
        }
        this.f21898b.applyStyle(this.f21897a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.e == null) {
            Configuration configuration = this.f21900d;
            if (configuration == null) {
                this.e = super.getResources();
            } else {
                this.e = createConfigurationContext(configuration).getResources();
            }
        }
        return this.e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f21899c == null) {
                this.f21899c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f21899c;
        }
        return getBaseContext().getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f21898b;
        if (theme != null) {
            return theme;
        }
        if (this.f21897a == 0) {
            this.f21897a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f21898b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i6) {
        if (this.f21897a != i6) {
            this.f21897a = i6;
            b();
        }
    }
}
