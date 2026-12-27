package D1;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.f3;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f866a;

    /* renamed from: b, reason: collision with root package name */
    public int f867b;

    /* renamed from: c, reason: collision with root package name */
    public int f868c;

    /* renamed from: d, reason: collision with root package name */
    public int f869d;

    public k(Cursor cursor) {
        this.f866a = cursor.getColumnIndexOrThrow("iconType");
        this.f869d = cursor.getColumnIndexOrThrow("icon");
        this.f867b = cursor.getColumnIndexOrThrow("iconPackage");
        this.f868c = cursor.getColumnIndexOrThrow("iconResource");
    }

    public Bitmap a(Cursor cursor, W2 w22, Context context) {
        int i6 = cursor.getInt(this.f866a);
        int i7 = this.f869d;
        Bitmap bitmap = null;
        if (i6 != 0) {
            boolean z5 = true;
            if (i6 != 1) {
                return null;
            }
            Bitmap h6 = f3.h(cursor, i7, context);
            if (h6 == null) {
                z5 = false;
            }
            w22.f17429C = z5;
            return h6;
        }
        String string = cursor.getString(this.f867b);
        String string2 = cursor.getString(this.f868c);
        if (!TextUtils.isEmpty(string) || !TextUtils.isEmpty(string2)) {
            Intent.ShortcutIconResource shortcutIconResource = new Intent.ShortcutIconResource();
            w22.f17432F = shortcutIconResource;
            shortcutIconResource.packageName = string;
            shortcutIconResource.resourceName = string2;
            bitmap = f3.g(context, string, string2);
        }
        if (bitmap == null) {
            return f3.h(cursor, i7, context);
        }
        return bitmap;
    }
}
