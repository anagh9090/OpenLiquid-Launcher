package D;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import m.C1895A;
import m.P;

/* loaded from: classes.dex */
public abstract class c {
    public static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification.Action.Builder(icon, charSequence, pendingIntent);
    }

    public static int b(P p5) {
        return p5.getBreakStrategy();
    }

    public static Drawable c(CompoundButton compoundButton) {
        return compoundButton.getButtonDrawable();
    }

    public static int d(Context context, int i6) {
        return context.getColor(i6);
    }

    public static int e(P p5) {
        return p5.getHyphenationFrequency();
    }

    public static int f(Drawable drawable) {
        return drawable.getLayoutDirection();
    }

    public static Object g(Context context) {
        return context.getSystemService(AppOpsManager.class);
    }

    public static boolean h(TextPaint textPaint, String str) {
        return textPaint.hasGlyph(str);
    }

    public static int i(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOpNoThrow(str, str2);
    }

    public static String j(String str) {
        return AppOpsManager.permissionToOp(str);
    }

    public static void k(Activity activity, String[] strArr, int i6) {
        activity.requestPermissions(strArr, i6);
    }

    public static void l(P p5, int i6) {
        p5.setBreakStrategy(i6);
    }

    public static void m(TextView textView, ColorStateList colorStateList) {
        textView.setCompoundDrawableTintList(colorStateList);
    }

    public static void n(TextView textView, PorterDuff.Mode mode) {
        textView.setCompoundDrawableTintMode(mode);
    }

    public static void o(P p5, int i6) {
        p5.setHyphenationFrequency(i6);
    }

    public static void p(Notification.Builder builder, Icon icon) {
        builder.setLargeIcon(icon);
    }

    public static boolean q(Drawable drawable, int i6) {
        return drawable.setLayoutDirection(i6);
    }

    public static void r(C1895A c1895a, boolean z5) {
        c1895a.setOverlapAnchor(z5);
    }

    public static void s(PopupWindow popupWindow, int i6) {
        popupWindow.setWindowLayoutType(i6);
    }

    public static boolean t(Activity activity) {
        return activity.shouldShowRequestPermissionRationale("android.permission.BLUETOOTH_CONNECT");
    }

    public static boolean u(Activity activity) {
        try {
            return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), "android.permission.BLUETOOTH_CONNECT")).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return activity.shouldShowRequestPermissionRationale("android.permission.BLUETOOTH_CONNECT");
        }
    }

    public static boolean v(Activity activity) {
        return activity.shouldShowRequestPermissionRationale("android.permission.BLUETOOTH_CONNECT");
    }

    public static Icon w(IconCompat iconCompat, Context context) {
        Icon createWithBitmap;
        int i6;
        int i7 = iconCompat.f5894a;
        String str = null;
        r2 = null;
        InputStream openInputStream = null;
        switch (i7) {
            case -1:
                return (Icon) iconCompat.f5895b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f5895b);
                break;
            case 2:
                if (i7 == -1 && (i6 = Build.VERSION.SDK_INT) >= 23) {
                    Object obj = iconCompat.f5895b;
                    if (i6 >= 28) {
                        str = x.e(obj);
                    } else {
                        try {
                            str = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                        }
                    }
                } else if (i7 == 2) {
                    String str2 = iconCompat.f5901j;
                    if (str2 != null && !TextUtils.isEmpty(str2)) {
                        str = iconCompat.f5901j;
                    } else {
                        str = ((String) iconCompat.f5895b).split(":", -1)[0];
                    }
                } else {
                    throw new IllegalStateException("called getResPackage() on " + iconCompat);
                }
                createWithBitmap = Icon.createWithResource(str, iconCompat.e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) iconCompat.f5895b, iconCompat.e, iconCompat.f5898f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) iconCompat.f5895b);
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 26) {
                    createWithBitmap = w.b((Bitmap) iconCompat.f5895b);
                    break;
                } else {
                    createWithBitmap = Icon.createWithBitmap(IconCompat.a((Bitmap) iconCompat.f5895b, false));
                    break;
                }
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    createWithBitmap = I.a.a(iconCompat.f());
                    break;
                } else if (context != null) {
                    Uri f6 = iconCompat.f();
                    String scheme = f6.getScheme();
                    if (!"content".equals(scheme) && !"file".equals(scheme)) {
                        try {
                            openInputStream = new FileInputStream(new File((String) iconCompat.f5895b));
                        } catch (FileNotFoundException unused2) {
                            f6.toString();
                        }
                    } else {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(f6);
                        } catch (Exception unused3) {
                            f6.toString();
                        }
                    }
                    if (openInputStream != null) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            createWithBitmap = w.b(BitmapFactory.decodeStream(openInputStream));
                            break;
                        } else {
                            createWithBitmap = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(openInputStream), false));
                            break;
                        }
                    } else {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.f());
                    }
                } else {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.f());
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.f5899h;
        if (mode != IconCompat.f5893k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }

    public static void x(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i6) {
        layerDrawable2.setLayerGravity(i6, layerDrawable.getLayerGravity(i6));
        layerDrawable2.setLayerWidth(i6, layerDrawable.getLayerWidth(i6));
        layerDrawable2.setLayerHeight(i6, layerDrawable.getLayerHeight(i6));
        layerDrawable2.setLayerInsetLeft(i6, layerDrawable.getLayerInsetLeft(i6));
        layerDrawable2.setLayerInsetRight(i6, layerDrawable.getLayerInsetRight(i6));
        layerDrawable2.setLayerInsetTop(i6, layerDrawable.getLayerInsetTop(i6));
        layerDrawable2.setLayerInsetBottom(i6, layerDrawable.getLayerInsetBottom(i6));
        layerDrawable2.setLayerInsetStart(i6, layerDrawable.getLayerInsetStart(i6));
        layerDrawable2.setLayerInsetEnd(i6, layerDrawable.getLayerInsetEnd(i6));
    }
}
