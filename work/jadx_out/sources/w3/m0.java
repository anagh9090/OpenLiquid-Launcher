package w3;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f24802a = new ConcurrentHashMap();

    public static Typeface a(Context context, String str) {
        AssetManager assets;
        if (context.getApplicationContext() != null) {
            assets = context.getApplicationContext().getAssets();
        } else {
            assets = context.getAssets();
        }
        return b(assets, str, Typeface.DEFAULT);
    }

    public static Typeface b(AssetManager assetManager, String str, Typeface typeface) {
        if (!str.isEmpty()) {
            ConcurrentHashMap concurrentHashMap = f24802a;
            Typeface typeface2 = (Typeface) concurrentHashMap.get(str);
            if (typeface2 != null) {
                return typeface2;
            }
            try {
                Typeface createFromAsset = Typeface.createFromAsset(assetManager, str);
                if (createFromAsset != null) {
                    Typeface typeface3 = (Typeface) concurrentHashMap.putIfAbsent(str, createFromAsset);
                    if (typeface3 != null) {
                        return typeface3;
                    }
                    return createFromAsset;
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return typeface;
    }
}
