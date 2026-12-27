package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.ys, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1497ys extends Jr {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f15661o;

    /* renamed from: p, reason: collision with root package name */
    public AssetFileDescriptor f15662p;

    /* renamed from: q, reason: collision with root package name */
    public FileInputStream f15663q;

    /* renamed from: r, reason: collision with root package name */
    public long f15664r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f15665s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f15666t;

    /* renamed from: u, reason: collision with root package name */
    public Object f15667u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1497ys(Context context, int i6) {
        super(false);
        this.f15661o = i6;
        switch (i6) {
            case 1:
                super(false);
                this.f15666t = context.getApplicationContext();
                return;
            default:
                this.f15666t = context.getContentResolver();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        int i6;
        AssetFileDescriptor openAssetFileDescriptor;
        long j6;
        long min;
        String host;
        Resources resourcesForApplication;
        int parseInt;
        Resources resources;
        long j7;
        long min2;
        switch (this.f15661o) {
            case 0:
                try {
                    try {
                        Uri normalizeScheme = c1455xu.f15463a.normalizeScheme();
                        this.f15667u = normalizeScheme;
                        h(c1455xu);
                        boolean equals = "content".equals(normalizeScheme.getScheme());
                        ContentResolver contentResolver = (ContentResolver) this.f15666t;
                        if (equals) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                            openAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(normalizeScheme, "*/*", bundle);
                        } else {
                            openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(normalizeScheme, "r");
                        }
                        this.f15662p = openAssetFileDescriptor;
                        if (openAssetFileDescriptor != null) {
                            long length = openAssetFileDescriptor.getLength();
                            FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
                            this.f15663q = fileInputStream;
                            long j8 = c1455xu.f15465c;
                            if (length != -1 && j8 > length) {
                                throw new C1059ot(2008, (Exception) null);
                            }
                            long startOffset = openAssetFileDescriptor.getStartOffset();
                            long skip = fileInputStream.skip(startOffset + j8) - startOffset;
                            if (skip == j8) {
                                if (length == -1) {
                                    FileChannel channel = fileInputStream.getChannel();
                                    long size = channel.size();
                                    if (size == 0) {
                                        this.f15664r = -1L;
                                        j6 = -1;
                                    } else {
                                        j6 = size - channel.position();
                                        this.f15664r = j6;
                                        if (j6 < 0) {
                                            throw new C1059ot(2008, (Exception) null);
                                        }
                                    }
                                } else {
                                    j6 = length - skip;
                                    this.f15664r = j6;
                                    if (j6 < 0) {
                                        throw new C1059ot(2008, (Exception) null);
                                    }
                                }
                                long j9 = c1455xu.f15466d;
                                if (j9 != -1) {
                                    if (j6 == -1) {
                                        min = j9;
                                    } else {
                                        min = Math.min(j6, j9);
                                    }
                                    this.f15664r = min;
                                }
                                this.f15665s = true;
                                k(c1455xu);
                                if (j9 == -1) {
                                    return this.f15664r;
                                }
                                return j9;
                            }
                            throw new C1059ot(2008, (Exception) null);
                        }
                        try {
                            throw new C1059ot(2000, new IOException("Could not open file descriptor for: ".concat(String.valueOf(normalizeScheme))));
                        } catch (IOException e) {
                            e = e;
                            if (true != (e instanceof FileNotFoundException)) {
                                i6 = 2000;
                            } else {
                                i6 = 2005;
                            }
                            throw new C1059ot(i6, e);
                        }
                    } catch (C1102ps e4) {
                        throw e4;
                    }
                } catch (IOException e6) {
                    e = e6;
                }
                break;
            default:
                this.f15667u = c1455xu;
                h(c1455xu);
                Uri normalizeScheme2 = c1455xu.f15463a.normalizeScheme();
                boolean equals2 = TextUtils.equals("rawresource", normalizeScheme2.getScheme());
                Context context = (Context) this.f15666t;
                if (equals2) {
                    resources = context.getResources();
                    List<String> pathSegments = normalizeScheme2.getPathSegments();
                    if (pathSegments.size() == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new C1059ot("Resource identifier must be an integer.", null, 1004);
                        }
                    } else {
                        throw new C1059ot(Up.j(pathSegments.size(), "rawresource:// URI must have exactly one path element, found "), null, 2000);
                    }
                } else if (TextUtils.equals("android.resource", normalizeScheme2.getScheme())) {
                    String path = normalizeScheme2.getPath();
                    path.getClass();
                    if (path.startsWith("/")) {
                        path = path.substring(1);
                    }
                    if (TextUtils.isEmpty(normalizeScheme2.getHost())) {
                        host = context.getPackageName();
                    } else {
                        host = normalizeScheme2.getHost();
                    }
                    if (host.equals(context.getPackageName())) {
                        resourcesForApplication = context.getResources();
                    } else {
                        try {
                            resourcesForApplication = context.getPackageManager().getResourcesForApplication(host);
                        } catch (PackageManager.NameNotFoundException e7) {
                            throw new C1059ot("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e7, 2005);
                        }
                    }
                    if (path.matches("\\d+")) {
                        try {
                            parseInt = Integer.parseInt(path);
                        } catch (NumberFormatException unused2) {
                            throw new C1059ot("Resource identifier must be an integer.", null, 1004);
                        }
                    } else {
                        parseInt = resourcesForApplication.getIdentifier(Up.o(host, ":", path), "raw", null);
                        if (parseInt == 0) {
                            throw new C1059ot("Resource not found.", null, 2005);
                        }
                    }
                    resources = resourcesForApplication;
                } else {
                    throw new C1059ot(AbstractC1854a.o("Unsupported URI scheme (", normalizeScheme2.getScheme(), "). Only android.resource is supported."), null, 1004);
                }
                try {
                    AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(parseInt);
                    if (openRawResourceFd != null) {
                        this.f15662p = openRawResourceFd;
                        long length2 = openRawResourceFd.getLength();
                        FileInputStream fileInputStream2 = new FileInputStream(this.f15662p.getFileDescriptor());
                        this.f15663q = fileInputStream2;
                        long j10 = c1455xu.f15465c;
                        try {
                            if (length2 != -1 && j10 > length2) {
                                throw new C1059ot(null, null, 2008);
                            }
                            long startOffset2 = this.f15662p.getStartOffset();
                            long skip2 = fileInputStream2.skip(startOffset2 + j10) - startOffset2;
                            if (skip2 == j10) {
                                if (length2 == -1) {
                                    FileChannel channel2 = fileInputStream2.getChannel();
                                    if (channel2.size() == 0) {
                                        this.f15664r = -1L;
                                        j7 = -1;
                                    } else {
                                        j7 = channel2.size() - channel2.position();
                                        this.f15664r = j7;
                                        if (j7 < 0) {
                                            throw new C1059ot(null, null, 2008);
                                        }
                                    }
                                } else {
                                    long j11 = length2 - skip2;
                                    this.f15664r = j11;
                                    if (j11 >= 0) {
                                        j7 = j11;
                                    } else {
                                        throw new C1059ot();
                                    }
                                }
                                long j12 = c1455xu.f15466d;
                                if (j12 != -1) {
                                    if (j7 == -1) {
                                        min2 = j12;
                                    } else {
                                        min2 = Math.min(j7, j12);
                                    }
                                    this.f15664r = min2;
                                }
                                this.f15665s = true;
                                k(c1455xu);
                                if (j12 == -1) {
                                    return this.f15664r;
                                }
                                return j12;
                            }
                            throw new C1059ot(null, null, 2008);
                        } catch (Uy e8) {
                            throw e8;
                        } catch (IOException e9) {
                            throw new C1059ot(null, e9, 2000);
                        }
                    }
                    throw new C1059ot("Resource is compressed: ".concat(String.valueOf(normalizeScheme2)), null, 2000);
                } catch (Resources.NotFoundException e10) {
                    throw new C1059ot(null, e10, 2005);
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        switch (this.f15661o) {
            case 0:
                if (i7 == 0) {
                    return 0;
                }
                long j6 = this.f15664r;
                if (j6 == 0) {
                    return -1;
                }
                if (j6 != -1) {
                    try {
                        i7 = (int) Math.min(j6, i7);
                    } catch (IOException e) {
                        throw new C1059ot(2000, e);
                    }
                }
                FileInputStream fileInputStream = this.f15663q;
                int i8 = AbstractC1230sp.f14158a;
                int read = fileInputStream.read(bArr, i6, i7);
                if (read == -1) {
                    return -1;
                }
                long j7 = this.f15664r;
                if (j7 != -1) {
                    this.f15664r = j7 - read;
                }
                y(read);
                return read;
            default:
                if (i7 == 0) {
                    return 0;
                }
                long j8 = this.f15664r;
                if (j8 == 0) {
                    return -1;
                }
                if (j8 != -1) {
                    try {
                        i7 = (int) Math.min(j8, i7);
                    } catch (IOException e4) {
                        throw new C1059ot(null, e4, 2000);
                    }
                }
                FileInputStream fileInputStream2 = this.f15663q;
                int i9 = AbstractC1230sp.f14158a;
                int read2 = fileInputStream2.read(bArr, i6, i7);
                if (read2 == -1) {
                    if (this.f15664r == -1) {
                        return -1;
                    }
                    throw new C1059ot("End of stream reached having not read sufficient data.", new EOFException(), 2000);
                }
                long j9 = this.f15664r;
                if (j9 != -1) {
                    this.f15664r = j9 - read2;
                }
                y(read2);
                return read2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        switch (this.f15661o) {
            case 0:
                return (Uri) this.f15667u;
            default:
                C1455xu c1455xu = (C1455xu) this.f15667u;
                if (c1455xu != null) {
                    return c1455xu.f15463a;
                }
                return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        switch (this.f15661o) {
            case 0:
                this.f15667u = null;
                try {
                    try {
                        try {
                            FileInputStream fileInputStream = this.f15663q;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            this.f15663q = null;
                            try {
                                AssetFileDescriptor assetFileDescriptor = this.f15662p;
                                if (assetFileDescriptor != null) {
                                    assetFileDescriptor.close();
                                }
                                this.f15662p = null;
                                if (this.f15665s) {
                                    this.f15665s = false;
                                    g();
                                    return;
                                }
                                return;
                            } catch (IOException e) {
                                throw new C1059ot(2000, e);
                            }
                        } catch (IOException e4) {
                            throw new C1059ot(2000, e4);
                        }
                    } catch (Throwable th) {
                        this.f15663q = null;
                        try {
                            AssetFileDescriptor assetFileDescriptor2 = this.f15662p;
                            if (assetFileDescriptor2 != null) {
                                assetFileDescriptor2.close();
                            }
                            this.f15662p = null;
                            if (this.f15665s) {
                                this.f15665s = false;
                                g();
                            }
                            throw th;
                        } catch (IOException e6) {
                            throw new C1059ot(2000, e6);
                        }
                    }
                } catch (Throwable th2) {
                    this.f15662p = null;
                    if (this.f15665s) {
                        this.f15665s = false;
                        g();
                    }
                    throw th2;
                }
            default:
                this.f15667u = null;
                try {
                    try {
                        try {
                            FileInputStream fileInputStream2 = this.f15663q;
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            this.f15663q = null;
                            try {
                                AssetFileDescriptor assetFileDescriptor3 = this.f15662p;
                                if (assetFileDescriptor3 != null) {
                                    assetFileDescriptor3.close();
                                }
                                this.f15662p = null;
                                if (this.f15665s) {
                                    this.f15665s = false;
                                    g();
                                    return;
                                }
                                return;
                            } catch (IOException e7) {
                                throw new C1059ot(null, e7, 2000);
                            }
                        } catch (IOException e8) {
                            throw new C1059ot(null, e8, 2000);
                        }
                    } catch (Throwable th3) {
                        this.f15663q = null;
                        try {
                            AssetFileDescriptor assetFileDescriptor4 = this.f15662p;
                            if (assetFileDescriptor4 != null) {
                                assetFileDescriptor4.close();
                            }
                            this.f15662p = null;
                            if (this.f15665s) {
                                this.f15665s = false;
                                g();
                            }
                            throw th3;
                        } catch (IOException e9) {
                            throw new C1059ot(null, e9, 2000);
                        }
                    }
                } catch (Throwable th4) {
                    this.f15662p = null;
                    if (this.f15665s) {
                        this.f15665s = false;
                        g();
                    }
                    throw th4;
                }
        }
    }
}
