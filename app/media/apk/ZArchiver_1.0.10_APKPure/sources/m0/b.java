package m0;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class b extends SimpleFileVisitor<Path> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f1043a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicLong f1044b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u0.d f1045c;

    public b(AtomicInteger atomicInteger, AtomicLong atomicLong, u0.d dVar) {
        this.f1043a = atomicInteger;
        this.f1044b = atomicLong;
        this.f1045c = dVar;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        Path path = (Path) obj;
        this.f1043a.incrementAndGet();
        this.f1044b.addAndGet(basicFileAttributes.size());
        u0.d dVar = this.f1045c;
        if (dVar != null && dVar.isCancelled()) {
            return FileVisitResult.TERMINATE;
        }
        return FileVisitResult.CONTINUE;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult visitFileFailed(Object obj, IOException iOException) {
        Path path = (Path) obj;
        if (iOException instanceof AccessDeniedException) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        return super.visitFileFailed(path, iOException);
    }
}
