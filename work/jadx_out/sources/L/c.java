package L;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import com.luutinhit.launcher6.s3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final s3 f2016a = new s3(2);

    /* renamed from: b, reason: collision with root package name */
    public static final D3.f f2017b = new D3.f(1);

    /* JADX WARN: Type inference failed for: r5v2, types: [E1.h, java.lang.Object] */
    public static E1.h a(Context context, List list) {
        android.support.v4.media.session.i.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < list.size(); i6++) {
                d dVar = (d) list.get(i6);
                ProviderInfo b2 = b(context.getPackageManager(), dVar, context.getResources());
                if (b2 == null) {
                    return new E1.h(1, false);
                }
                arrayList.add(c(context, dVar, b2.authority));
            }
            ?? obj = new Object();
            obj.f1070k = 0;
            obj.f1071l = arrayList;
            return obj;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [L.b, java.lang.Object] */
    public static ProviderInfo b(PackageManager packageManager, d dVar, Resources resources) {
        android.support.v4.media.session.i.a("FontProvider.getProvider");
        try {
            List list = dVar.f2021d;
            String str = dVar.f2018a;
            String str2 = dVar.f2019b;
            if (list == null) {
                list = G.b.l(0, resources);
            }
            ?? obj = new Object();
            obj.f2013a = str;
            obj.f2014b = str2;
            obj.f2015c = list;
            s3 s3Var = f2016a;
            ProviderInfo providerInfo = (ProviderInfo) s3Var.h(obj);
            if (providerInfo != null) {
                return providerInfo;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (resolveContentProvider != null) {
                if (resolveContentProvider.packageName.equals(str2)) {
                    Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
                    ArrayList arrayList = new ArrayList();
                    for (Signature signature : signatureArr) {
                        arrayList.add(signature.toByteArray());
                    }
                    D3.f fVar = f2017b;
                    Collections.sort(arrayList, fVar);
                    for (int i6 = 0; i6 < list.size(); i6++) {
                        ArrayList arrayList2 = new ArrayList((Collection) list.get(i6));
                        Collections.sort(arrayList2, fVar);
                        if (arrayList.size() == arrayList2.size()) {
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                if (!Arrays.equals((byte[]) arrayList.get(i7), (byte[]) arrayList2.get(i7))) {
                                    break;
                                }
                            }
                            s3Var.p(obj, resolveContentProvider);
                            return resolveContentProvider;
                        }
                    }
                    Trace.endSection();
                    return null;
                }
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
        } finally {
            Trace.endSection();
        }
    }

    public static i[] c(Context context, d dVar, String str) {
        a hVar;
        int i6;
        int i7;
        Uri withAppendedId;
        int i8;
        boolean z5;
        android.support.v4.media.session.i.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                hVar = new R0.f(context, build);
            } else {
                hVar = new f5.h(context, build);
            }
            Cursor cursor = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                android.support.v4.media.session.i.a("ContentQueryWrapper.query");
                try {
                    cursor = hVar.h(build, strArr, new String[]{dVar.f2020c});
                    Trace.endSection();
                    if (cursor != null && cursor.getCount() > 0) {
                        int columnIndex = cursor.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursor.getColumnIndex("_id");
                        int columnIndex3 = cursor.getColumnIndex("file_id");
                        int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursor.getColumnIndex("font_weight");
                        int columnIndex6 = cursor.getColumnIndex("font_italic");
                        while (cursor.moveToNext()) {
                            if (columnIndex != -1) {
                                i6 = cursor.getInt(columnIndex);
                            } else {
                                i6 = 0;
                            }
                            if (columnIndex4 != -1) {
                                i7 = cursor.getInt(columnIndex4);
                            } else {
                                i7 = 0;
                            }
                            if (columnIndex3 == -1) {
                                withAppendedId = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                            } else {
                                withAppendedId = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                            }
                            Uri uri = withAppendedId;
                            if (columnIndex5 != -1) {
                                i8 = cursor.getInt(columnIndex5);
                            } else {
                                i8 = 400;
                            }
                            if (columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            arrayList2.add(new i(uri, i7, i8, z5, i6));
                        }
                        arrayList = arrayList2;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    hVar.close();
                    return (i[]) arrayList.toArray(new i[0]);
                } finally {
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                hVar.close();
                throw th;
            }
        } finally {
        }
    }
}
