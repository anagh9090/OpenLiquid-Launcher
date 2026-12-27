package com.luutinhit.launcher6.appslibrary;

import android.content.ContentUris;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.ContactsContract;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.leftpage.widgets.FavoriteContactWidget;
import com.luutinhit.weather.WeatherFragment;
import j3.C1842a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17713k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f17714l;

    public /* synthetic */ k(int i6, Object obj) {
        this.f17713k = i6;
        this.f17714l = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, com.luutinhit.launcher6.leftpage.widgets.F] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        CharSequence charSequence;
        Bitmap bitmap;
        Cursor query;
        Uri withAppendedId;
        int i6;
        BitmapFactory.Options options;
        InputStream openContactPhotoInputStream;
        int i7;
        int i8;
        Bitmap createScaledBitmap;
        int i9;
        int i10 = 0;
        Object obj = this.f17714l;
        switch (this.f17713k) {
            case 0:
                Thread.currentThread().getName();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) obj;
                int size = arrayList2.size();
                String str = "";
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    C1558c c1558c = (C1558c) obj2;
                    if (c1558c != null) {
                        charSequence = c1558c.f18371y;
                    } else {
                        charSequence = null;
                    }
                    if (charSequence != null && charSequence.length() > 0) {
                        String trim = charSequence.toString().toUpperCase().trim();
                        if (!trim.isEmpty()) {
                            String substring = trim.substring(0, 1);
                            if (!str.equals(substring)) {
                                arrayList.add(new C1842a(1, substring));
                                str = substring;
                            }
                            arrayList.add(new C1842a(0, c1558c));
                        }
                    }
                }
                return arrayList;
            case 1:
                int i12 = FavoriteContactWidget.f18630s1;
                FavoriteContactWidget favoriteContactWidget = (FavoriteContactWidget) obj;
                Thread.currentThread().getName();
                ArrayList arrayList3 = favoriteContactWidget.h1;
                if (arrayList3 == null) {
                    favoriteContactWidget.h1 = new ArrayList();
                } else {
                    arrayList3.clear();
                }
                Cursor query2 = favoriteContactWidget.f18631b1.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"_id", "display_name", "starred"}, "starred='1'", null, null);
                if (query2 != null) {
                    int columnIndexOrThrow = query2.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = query2.getColumnIndexOrThrow("display_name");
                    int i13 = 0;
                    while (query2.moveToNext() && i13 < 8) {
                        ?? obj3 = new Object();
                        ArrayList arrayList4 = new ArrayList();
                        obj3.f18626a = query2.getString(columnIndexOrThrow);
                        obj3.f18627b = query2.getString(columnIndexOrThrow2);
                        try {
                            withAppendedId = ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, Long.valueOf(obj3.f18626a).longValue());
                            i6 = 96;
                            try {
                                Launcher launcher = favoriteContactWidget.f897P0;
                                if (launcher != null && launcher.getDeviceProfile() != null) {
                                    i6 = Math.max(96, (int) (favoriteContactWidget.f897P0.getDeviceProfile().f17776G * 0.85f));
                                } else {
                                    i6 = Math.max(96, favoriteContactWidget.getResources().getDimensionPixelSize(R.dimen.change_icon_size));
                                }
                            } catch (Throwable unused) {
                            }
                            options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            openContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(favoriteContactWidget.f18631b1.getContentResolver(), withAppendedId);
                        } catch (Throwable unused2) {
                        }
                        if (openContactPhotoInputStream == null) {
                            if (openContactPhotoInputStream != null) {
                                openContactPhotoInputStream.close();
                            }
                            bitmap = null;
                            obj3.f18629d = bitmap;
                            query = favoriteContactWidget.f18631b1.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=" + obj3.f18626a, null, null);
                            if (query == null) {
                                int columnIndex = query.getColumnIndex("data1");
                                while (query.moveToNext()) {
                                    if (columnIndex >= 0) {
                                        arrayList4.add(query.getString(columnIndex));
                                    }
                                }
                                query.close();
                            }
                            obj3.f18628c = arrayList4;
                            favoriteContactWidget.h1.add(obj3);
                            i13++;
                        } else {
                            try {
                                BitmapFactory.decodeStream(openContactPhotoInputStream, null, options);
                                openContactPhotoInputStream.close();
                                int i14 = options.outWidth;
                                if (i14 > 0 && (i9 = options.outHeight) > 0) {
                                    int i15 = i14 / 2;
                                    int i16 = i9 / 2;
                                    i7 = 1;
                                    while (i15 / i7 >= i6 && i16 / i7 >= i6) {
                                        i7 *= 2;
                                    }
                                } else {
                                    i7 = 1;
                                }
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inSampleSize = i7;
                                openContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(favoriteContactWidget.f18631b1.getContentResolver(), withAppendedId);
                                if (openContactPhotoInputStream != null) {
                                    try {
                                        bitmap = BitmapFactory.decodeStream(openContactPhotoInputStream, null, options2);
                                    } finally {
                                    }
                                } else {
                                    bitmap = null;
                                }
                                if (openContactPhotoInputStream != null) {
                                    openContactPhotoInputStream.close();
                                }
                                if (bitmap != null && ((bitmap.getWidth() > (i8 = i6 * 2) || bitmap.getHeight() > i8) && (createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i6, i6, true)) != bitmap)) {
                                    bitmap.recycle();
                                    bitmap = createScaledBitmap;
                                }
                                obj3.f18629d = bitmap;
                                query = favoriteContactWidget.f18631b1.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=" + obj3.f18626a, null, null);
                                if (query == null) {
                                }
                                obj3.f18628c = arrayList4;
                                favoriteContactWidget.h1.add(obj3);
                                i13++;
                            } finally {
                            }
                        }
                    }
                    query2.close();
                    i10 = i13;
                }
                return Integer.valueOf(i10);
            default:
                return WeatherFragment.Y((List) obj);
        }
    }
}
