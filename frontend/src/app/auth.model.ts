export type UserRole = 'ADMIN' | 'PENJUAL' | 'PEMBELI';

export interface AuthUser {
  token: string;
  tokenType: string;
  username: string;
  name: string;
  role: UserRole;
}
