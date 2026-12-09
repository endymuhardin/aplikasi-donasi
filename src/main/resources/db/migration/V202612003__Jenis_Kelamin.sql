-- kolom jenis_kelamin hanya boleh diisi value PRIA atau WANITA
-- tidak boleh Laki-laki, Jantan, L
-- enum di postgres case sensitive, 
-- tidak boleh diisi Pria, tapi harus PRIA

alter table donatur add column jenis_kelamin varchar(6) CHECK (jenis_kelamin IN ('PRIA', 'WANITA'));