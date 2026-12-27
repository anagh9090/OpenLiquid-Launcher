package com.luutinhit.launcher6.compat;

import android.app.Activity;
import android.app.ActivityOptions;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.widget.Toast;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.f3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import w3.C2191m;

/* loaded from: classes.dex */
public final class e extends c {

    /* renamed from: f, reason: collision with root package name */
    public final UserManager f17864f;
    public final PackageManager g;

    public e(Context context) {
        super(context);
        this.g = context.getPackageManager();
        this.f17864f = (UserManager) context.getSystemService("user");
    }

    public static UserHandle m(AppWidgetProviderInfo appWidgetProviderInfo) {
        if ((appWidgetProviderInfo instanceof C1561c2) && ((C1561c2) appWidgetProviderInfo).f17849k) {
            return Process.myUserHandle();
        }
        if (appWidgetProviderInfo != null) {
            try {
                UserHandle profile = appWidgetProviderInfo.getProfile();
                if (profile != null) {
                    return profile;
                }
            } catch (Exception unused) {
            }
        }
        return Process.myUserHandle();
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final boolean a(int i6, AppWidgetProviderInfo appWidgetProviderInfo, Bundle bundle) {
        if (appWidgetProviderInfo != null && appWidgetProviderInfo.provider != null) {
            if ((appWidgetProviderInfo instanceof C1561c2) && ((C1561c2) appWidgetProviderInfo).f17849k) {
                return true;
            }
            try {
                return this.f17861a.bindAppWidgetIdIfAllowed(i6, m(appWidgetProviderInfo), appWidgetProviderInfo.provider, bundle);
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final C1561c2 b(ComponentName componentName, q qVar) {
        List<AppWidgetProviderInfo> installedProvidersForProfile;
        if (componentName != null && qVar != null && (installedProvidersForProfile = this.f17861a.getInstalledProvidersForProfile(qVar.f17880a)) != null) {
            for (AppWidgetProviderInfo appWidgetProviderInfo : installedProvidersForProfile) {
                if (appWidgetProviderInfo != null && componentName.equals(appWidgetProviderInfo.provider)) {
                    return C1561c2.c(this.f17862b, appWidgetProviderInfo);
                }
            }
        }
        return null;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final List c() {
        List<UserHandle> userProfiles;
        ArrayList arrayList = new ArrayList();
        UserManager userManager = this.f17864f;
        if (userManager != null && (userProfiles = userManager.getUserProfiles()) != null) {
            Iterator<UserHandle> it = userProfiles.iterator();
            while (it.hasNext()) {
                List<AppWidgetProviderInfo> installedProvidersForProfile = this.f17861a.getInstalledProvidersForProfile(it.next());
                if (installedProvidersForProfile != null) {
                    arrayList.addAll(installedProvidersForProfile);
                }
            }
        }
        return arrayList;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final HashMap d() {
        List<UserHandle> userProfiles;
        ComponentName componentName;
        HashMap hashMap = new HashMap();
        UserManager userManager = this.f17864f;
        if (userManager != null && (userProfiles = userManager.getUserProfiles()) != null) {
            for (UserHandle userHandle : userProfiles) {
                q a6 = q.a(userHandle);
                List<AppWidgetProviderInfo> installedProvidersForProfile = this.f17861a.getInstalledProvidersForProfile(userHandle);
                if (installedProvidersForProfile != null) {
                    for (AppWidgetProviderInfo appWidgetProviderInfo : installedProvidersForProfile) {
                        if (appWidgetProviderInfo != null && (componentName = appWidgetProviderInfo.provider) != null) {
                            hashMap.put(new C2191m(componentName, a6), appWidgetProviderInfo);
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final Bitmap e(C1561c2 c1561c2, Bitmap bitmap, int i6, int i7) {
        if (c1561c2 != null) {
            UserHandle m5 = m(c1561c2);
            if (!c1561c2.f17849k && !m5.equals(Process.myUserHandle())) {
                Resources resources = this.f17862b.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.profile_badge_minimum_top);
                int min = Math.min(resources.getDimensionPixelSize(R.dimen.profile_badge_size), Math.min(i6, i7 - dimensionPixelSize));
                Rect rect = new Rect(0, 0, min, min);
                int max = Math.max(i7 - min, dimensionPixelSize);
                if (resources.getConfiguration().getLayoutDirection() == 1) {
                    rect.offset(0, max);
                } else {
                    rect.offset(bitmap.getWidth() - min, max);
                }
                Drawable userBadgedDrawableForDensity = this.g.getUserBadgedDrawableForDensity(new BitmapDrawable(resources, bitmap), m5, rect, 0);
                if (userBadgedDrawableForDensity instanceof BitmapDrawable) {
                    return ((BitmapDrawable) userBadgedDrawableForDensity).getBitmap();
                }
                bitmap.eraseColor(0);
                Canvas canvas = new Canvas(bitmap);
                userBadgedDrawableForDensity.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                userBadgedDrawableForDensity.draw(canvas);
                canvas.setBitmap(null);
            }
        }
        return bitmap;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final q h(C1561c2 c1561c2) {
        if (c1561c2 != null && !c1561c2.f17849k) {
            return q.a(m(c1561c2));
        }
        return q.b();
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final Drawable i(C1561c2 c1561c2, X0 x02) {
        if (c1561c2 != null) {
            Context context = this.f17862b;
            if (c1561c2.f17849k) {
                return x02.r(((AppWidgetProviderInfo) c1561c2).icon, ((AppWidgetProviderInfo) c1561c2).provider.getPackageName());
            }
            try {
                return c1561c2.loadIcon(context, T1.b().e.f18283i);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final String j(C1561c2 c1561c2) {
        if (c1561c2 == null) {
            return "";
        }
        PackageManager packageManager = this.g;
        if (c1561c2.f17849k) {
            return f3.J(((AppWidgetProviderInfo) c1561c2).label);
        }
        try {
            String loadLabel = c1561c2.loadLabel(packageManager);
            if (loadLabel != null) {
                return loadLabel.toString();
            }
            return f3.J(((AppWidgetProviderInfo) c1561c2).label);
        } catch (Exception unused) {
            return f3.J(((AppWidgetProviderInfo) c1561c2).label);
        }
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final Drawable k(C1561c2 c1561c2) {
        if (c1561c2 == null) {
            return null;
        }
        return c1561c2.loadPreviewImage(this.f17862b, 0);
    }

    @Override // com.luutinhit.launcher6.compat.c
    public final boolean l(C1561c2 c1561c2, int i6, Launcher launcher, AppWidgetHost appWidgetHost, int i7) {
        Activity activity;
        Bundle bundle;
        ActivityOptions makeBasic;
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        if (c1561c2 != null) {
            try {
                if (f3.f18257j) {
                    makeBasic = ActivityOptions.makeBasic();
                    pendingIntentBackgroundActivityStartMode = makeBasic.setPendingIntentBackgroundActivityStartMode(1);
                    bundle = pendingIntentBackgroundActivityStartMode.toBundle();
                } else {
                    bundle = null;
                }
                activity = launcher;
                try {
                    appWidgetHost.startAppWidgetConfigureActivityForResult(activity, i6, 0, i7, bundle);
                    return true;
                } catch (ActivityNotFoundException | SecurityException unused) {
                    Toast.makeText(activity, R.string.activity_not_found, 0).show();
                    return false;
                }
            } catch (ActivityNotFoundException | SecurityException unused2) {
                activity = launcher;
            } catch (Throwable unused3) {
            }
        }
        return false;
    }
}
