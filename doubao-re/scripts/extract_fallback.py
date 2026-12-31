import pefile, zstandard, tarfile, os, sys
exe = os.path.join(os.environ.get('RUNNER_TEMP', '.'), 'Doubao_installer_2.41.16.exe')
out = os.path.abspath('app_extracted')
os.makedirs(out, exist_ok=True)
pe = pefile.PE(exe, fast_load=True)
pe.parse_data_directories(directories=[pefile.DIRECTORY_ENTRY['IMAGE_DIRECTORY_ENTRY_RESOURCE']])
ok = False
for e in pe.DIRECTORY_ENTRY_RESOURCE.entries:
    if e.name is not None and str(e.name) == 'ZIP':
        for e2 in e.directory.entries:
            for e3 in e2.directory.entries:
                d = e3.data.struct
                off = pe.get_offset_from_rva(d.OffsetToData)
                with open('rsrc_zip.bin', 'wb') as f:
                    f.write(pe.__data__[off:off + d.Size])
                ok = True
                break
print('rsrc extracted', ok)
with open('rsrc_zip.bin', 'rb') as f, open('rsrc.tar', 'wb') as o:
    zstandard.ZstdDecompressor().copy_stream(f, o)
print('zstd ok')
with tarfile.open('rsrc.tar') as t:
    t.extractall(out)
print('tar ok', len(os.listdir(out)))
