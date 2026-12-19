package dev.sakana.spw.prism.tools

import dev.sakana.spw.prism.host.HostBytecodeIndex
import dev.sakana.spw.prism.host.HostUiDiscovery
import java.nio.file.Path

/** Runs the host structural discovery against a host code source (directory or jar-like file). */
fun main(args: Array<String>) {
    val path = Path.of(
        args.getOrNull(0)
            ?: "C:\\Program Files (x86)\\Steam\\steamapps\\common\\Salt Player for Windows\\app\\ffmpeg-x64.dll",
    )
    val index = HostBytecodeIndex.read(path)
    println("indexed methods=${index.methods.size} fields=${index.fields.size}")
    val targets = HostUiDiscovery.discover(index)
    println("OK")
    println("page=${targets.page}")
    println("caption.entry=${targets.caption?.entry}")
    println("caption.control=${targets.caption?.control}")
    println("theme=${targets.theme}")
    println("warnings=${targets.warnings}")
}
