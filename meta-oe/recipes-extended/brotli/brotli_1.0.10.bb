SUMMARY = "Lossless compression library and tool"
DESCRIPTION = "Brotli is a generic-purpose lossless compression algorithm \
that it is similar in speed to deflate but offers more dense compression."
HOMEPAGE = "https://github.com/google/brotli"
BUGTRACKER = "https://github.com/google/brotli/issues"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${S}/LICENSE;md5=941ee9cd1609382f946352712a319b4b"

SRC_URI = "git://github.com/google/brotli.git;branch=v1.0;protocol=https \
           file://838.patch "
# tag 1.0.10
SRCREV = "3646606894cd8b8c75d79a569b6c95a33c699d63"
S = "${WORKDIR}/git"

inherit cmake lib_package

do_install:append () {
	for lib in $(ls ${D}${libdir}/*-static.a); do
		mv -v "${lib}" "$(echo ${lib} | sed s/-static//)"
	done
}

BBCLASSEXTEND = "native"

# fixed-version: tag 1.0.10 contains the CVE-2026-111497 fix
CVE_CHECK_IGNORE += "CVE-2026-111497"
