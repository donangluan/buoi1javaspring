import React, {useEffect, useState} from "react";

function NhanVienList(){
    const [nhanviens, setnhanviens] = useState([])

    useEffect(() => {
        fetch("http://localhost:8080/api/nhanvien")
            .then(res => res.json())
            .then((data) =>{
                console.log("dữ liệu nhận được từ backend: ", data);
                setnhanviens(data);
                }

            )
            .catch((err) => console.error("lỗi gọi api: " ,err));
    }, []);

    return(
        <div>
            <h2>danh sách sản phẩm</h2>
            <table border="1" cellPadding="8">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Họ tên</th>
                    <th>Giới tính</th>
                    <th>Ngày sinh</th>
                    <th>SĐT</th>
                    <th>Địa chỉ</th>
                    <th>Lương</th>
                </tr>
                </thead>
                <tbody>
                {nhanviens.map((nv) => (
                    <tr key={nv.id}>
                        <td>{nv.id}</td>
                        <td>{nv.ten}</td>
                        <td>{nv.gioiTinh}</td>
                        <td>{nv.ngaySinh}</td>
                        <td>{nv.soDienThoai}</td>
                        <td>{nv.diaChi}</td>
                        <td>{nv.luong}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    )
}

export default NhanVienList;